package io.github.cdsap.projectgenerator.cli

import com.github.ajalt.clikt.core.UsageError
import com.github.ajalt.clikt.core.parse
import io.github.cdsap.projectgenerator.model.Gradle
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.io.TempDir
import java.io.File

class XdlCliTest {
    @TempDir
    lateinit var root: File

    private fun rejected(reason: String, vararg args: String) {
        val output = root.resolve("output")
        val error = assertThrows<UsageError> {
            GenerateProjects().parse(listOf("--modules", "10", "--output-dir", output.path) + args)
        }
        assertTrue(error.message.orEmpty().contains(reason), error.message)
        assertFalse(output.exists())
    }

    @Test
    fun `generate Android XDL with explicit DI none and no optional plugins`() {
        val file = root.resolve("android.yaml")
        file.writeText("project:\n  jdk: '21'\nadditionalSettingsPlugins: []\nadditionalBuildGradleRootPlugins: []")
        val output = root.resolve("android")
        GenerateProjects().parse(
            listOf(
                "--type", "android", "--language", "xdl", "--di", "none", "--modules", "6", "--layers", "3",
                "--generate-unit-test", "--versions-file", file.path, "--output-dir", output.path
            )
        )
        assertTrue(output.resolve("settings.gradle.xdl").readText().contains("generated.android.xdl"))
        assertTrue(output.walk().any { it.name == "build.gradle.xdl" && "applicationId" in it.readText() })
        rejected("Disable additional plugins", "--type", "android", "--language", "all", "--di", "none")
    }

    @Test
    fun `Android XDL rejects unsupported CLI and YAML profiles before writing`() {
        val android = arrayOf("--type", "android", "--language", "xdl")
        rejected("Android XDL Hilt", *android, "--di", "hilt")
        val file = root.resolve("versions.yaml")
        file.writeText("android:\n  kotlinMultiplatformLibrary: true")
        rejected("JDK 21", *android, "--di", "none", "--versions-file", file.path)
    }

    @Test
    fun `Android XDL Room accepts KSP2 none and Hilt profiles and rejects other processors`() {
        val file = root.resolve("room.yaml")
        val base = "additionalSettingsPlugins: []\nadditionalBuildGradleRootPlugins: []\nandroid:\n  roomDatabase: true\n"
        val args = arrayOf("--type", "android", "--language", "xdl", "--versions-file", file.path)
        file.writeText("project:\n  jdk: '21'\n$base")
        generate("room-none", *args, "--di", "none", "--generate-unit-test")
        assertTrue(root.resolve("room-none/settings.gradle.xdl").readText().contains("room true"))
        file.writeText(base)
        generate("room-hilt", *args, "--di", "hilt", "--generate-unit-test")
        assertTrue(root.resolve("room-hilt/settings.gradle.xdl").readText().contains("room true"))
        file.writeText("additionalSettingsPlugins: []\nadditionalBuildGradleRootPlugins: []\n")
        generate("room-hilt-cli", *args, "--di", "hilt", "--room-database")
        assertTrue(root.resolve("room-hilt-cli/settings.gradle.xdl").readText().contains("room true"))
        for (processor in listOf("KSP", "KAPT")) {
            file.writeText("project:\n  jdk: '21'\n$base" + "kotlin:\n  kotlinProcessor:\n    processor: $processor\n")
            rejected("KSP1 and KAPT remain disabled", *args, "--di", "none")
        }
        file.writeText("project:\n  jdk: '21'\n$base")
        rejected("only --di none or --di hilt", *args, "--di", "metro")
        rejected("no KMP", *args, "--di", "none", "--android-kotlin-multiplatform-library")
    }

    @Test
    fun `Android XDL KMP CLI and YAML select libraries and reject unverified tuples before writing`() {
        val file = root.resolve("kmp.yaml")
        val base = "project:\n  jdk: '21'\nadditionalSettingsPlugins: []\nadditionalBuildGradleRootPlugins: []\n"
        val args = arrayOf("--type", "android", "--language", "xdl", "--di", "none", "--versions-file", file.path)
        val flag = "--android-kotlin-multiplatform-library"
        file.writeText(base)
        generate("kmp-cli", *args, flag, "--generate-unit-test")
        file.writeText(base + "android:\n  kotlinMultiplatformLibrary: true\n")
        generate("kmp-yaml", *args, "--generate-unit-test")
        listOf("kmp-cli", "kmp-yaml").forEach { name ->
            assertTrue(root.resolve(name).walk().any { it.name == "build.gradle.xdl" && it.readText().startsWith("androidKmpLibrary {") })
            assertTrue(root.resolve(name).walk().any { it.name == "androidHostTest" })
        }
        val unsupported = listOf(
            "JDK 21" to "project:\n  jdk: '23'\n",
            "AGP 9.5.3" to "android:\n  agp: '9.4.0'\n",
            "Kotlin" to "kotlin:\n  kgp: '2.4.0'\n",
            "processor" to "kotlin:\n  kotlinProcessor:\n    processor: KAPT\n",
            "processor" to "kotlin:\n  kotlinProcessor:\n    processor: KSP\n",
            "Room" to "android:\n  roomDatabase: true\n",
        )
        for ((reason, override) in unsupported) {
            val profile =
                base.substringAfter("  jdk: '21'\n") +
                    (if (override.startsWith("project:")) "" else "project:\n  jdk: '21'\n") + override
            file.writeText(profile)
            rejected(reason, *args, flag)
            val yaml =
                if (override.startsWith("android:")) {
                    profile + "  kotlinMultiplatformLibrary: true\n"
                } else {
                    profile + "android:\n  kotlinMultiplatformLibrary: true\n"
                }
            file.writeText(yaml)
            rejected(reason, *args)
        }
        file.writeText(base)
        rejected("--di none", *args, flag, "--di", "hilt")
        rejected("--di none", *args, flag, "--di", "metro")
    }

    @Test
    fun `Android XDL Metro accepts the verified profile and rejects unverified overrides before writing`() {
        val file = root.resolve("metro.yaml")
        val profile = "project:\n  jdk: '21'\nadditionalSettingsPlugins: []\nadditionalBuildGradleRootPlugins: []\n"
        val args = arrayOf("--type", "android", "--language", "xdl", "--di", "metro", "--versions-file", file.path)
        file.writeText(profile)
        generate("metro", *args)
        assertTrue(root.resolve("metro/settings.gradle.xdl").readText().contains("metro true"))
        rejected("requires Gradle", *args, "--gradle", Gradle.latest().version)
        rejected("only --di none or --di hilt", *args, "--room-database")
        rejected("KMP libraries require --di none", *args, "--android-kotlin-multiplatform-library")
        rejected("does not support Develocity", *args, "--develocity")
        for (override in listOf("metro: '1.6.0'", "metroPlugin: '1.6.0'", "agp: '9.5.2'")) {
            file.writeText(profile + "android:\n  $override\n")
            rejected("Metro requires", *args)
        }
        file.writeText(profile.replace("'21'", "'23'"))
        rejected("Metro requires", *args)
        file.writeText(profile + "kotlin:\n  kgp: '2.4.0'\n")
        rejected("Kotlin", *args)
        for (feature in listOf("roomDatabase", "kotlinMultiplatformLibrary")) {
            file.writeText(profile + "android:\n  $feature: true\n")
            val reason = if (feature == "roomDatabase") "only --di none or --di hilt" else "KMP libraries require --di none"
            rejected(reason, *args)
        }
        file.writeText(profile + "kotlin:\n  kotlinProcessor:\n    processor: KAPT\n")
        rejected("KSP2 processor settings", *args)
        file.writeText("di: METRO\n" + profile + "android:\n  metroPlugin: 'unverified'\n")
        rejected("Metro requires", *args)
    }

    @Test
    fun `XDL validates capabilities before writing`() {
        rejected("Android XDL Hilt", "--language", "xdl")
        val jvm = arrayOf("--type", "jvm", "--language", "xdl")
        rejected("HTTPS", *jvm, "--develocity-url", "http://example.invalid")
        rejected("HTTPS", *jvm, "--develocity-url", "https://user@example.invalid")
        rejected("requires Gradle", *jvm, "--gradle", Gradle.latest().version)
        rejected("requires Gradle", *jvm, "--gradle", "9.10.0-milestone-99")
    }

    @Test
    fun `unverified Android XDL Hilt CLI and YAML combinations fail before writing`() {
        val file = root.resolve("versions.yaml")
        for (language in listOf("xdl", "all")) {
            val expected = if (language == "all") "Android --language all" else "Android XDL Hilt"
            rejected(expected, "--type", "android", "--language", language, "--di", "hilt")
            for (processor in listOf("KSP", "KAPT")) {
                file.writeText(
                    "di: HILT\nkotlin:\n  kotlinProcessor:\n    processor: $processor\n" +
                        "additionalSettingsPlugins: []\nadditionalBuildGradleRootPlugins: []\n",
                )
                rejected(
                    expected,
                    "--type",
                    "android",
                    "--language",
                    language,
                    "--versions-file",
                    file.path,
                )
            }
        }
    }

    @Test
    fun `verified Android Hilt XDL profile generates through public CLI`() {
        val file = root.resolve("hilt.yaml")
        file.writeText("additionalSettingsPlugins: []\nadditionalBuildGradleRootPlugins: []\n")
        generate("hilt", "--type", "android", "--language", "xdl", "--di", "hilt", "--versions-file", file.path)
        val reaction = root.resolve("hilt/build-logic/src/main/kotlin/com/logic/xdl/AndroidReactions.kt").readText()
        assertTrue(reaction.contains("enableAggregatingTask = false"))
        rejected("Android --language all requires --di none", "--type", "android", "--language", "all", "--versions-file", file.path)
    }

    @Test
    fun `unverified Hilt YAML versions and feature combinations leave no output`() {
        val file = root.resolve("hilt.yaml")
        val baseline = "additionalSettingsPlugins: []\nadditionalBuildGradleRootPlugins: []\n"
        val args = arrayOf("--type", "android", "--language", "xdl", "--versions-file", file.path)
        for ((reason, override) in listOf(
            "Android XDL Hilt" to "project:\n  jdk: '21'",
            "Kotlin and kotlinTest 2.5.0" to "kotlin:\n  kgp: '2.4.0'",
            "Android XDL Hilt" to "kotlin:\n  ksp: '2.3.3'",
            "Kotlin and kotlinTest 2.5.0" to "kotlin:\n  kotlinTest: '2.4.0'",
            "JUnit 4.13.2" to "testing:\n  junit4: '4.12'",
            "Android XDL Hilt" to "android:\n  agp: '9.4.0'",
            "Android XDL Hilt" to "android:\n  hilt: '2.56.2'",
            "Android XDL Hilt" to "android:\n  hiltAandroidx: '1.2.0'",
            "KMP libraries require --di none" to "android:\n  kotlinMultiplatformLibrary: true",
            "Android XDL Hilt" to "project:\n  develocityUrl: https://example.invalid"
        )) {
            file.writeText(baseline + override)
            rejected(reason, *args)
        }
        file.writeText(baseline)
        rejected("requires Gradle", *args, "--gradle", Gradle.latest().version)
        rejected("KMP libraries require --di none", *args, "--android-kotlin-multiplatform-library")
        rejected("Android XDL Hilt", *args, "--develocity")
    }

    @Test
    fun `reject unverified profiles before creating directories`() {
        val file = root.resolve("versions.yaml")
        val args = arrayOf("--type", "jvm", "--language", "xdl", "--versions-file", file.path)
        file.writeText("project:\n  jdk: '17'")
        rejected("project.jdk", *args)
        file.writeText("kotlin:\n  kgp: '2.4.0'")
        rejected("Kotlin", *args)
        file.writeText("additionalSettingsPlugins:\n  - id: custom.plugin\n    version: '1'")
        rejected("additionalSettingsPlugins", *args)
        file.writeText("project:\n  ccud: '1.0'")
        rejected("CCUD", *args, "--develocity")
    }

    @Test
    fun `XDL develocity requires opt in and honors CLI URL over YAML`() {
        val file = root.resolve("versions.yaml")
        file.writeText("project:\n  develocityUrl: https://yaml.invalid")
        val args = arrayOf("--type", "jvm", "--language", "xdl", "--versions-file", file.path)
        generate("disabled", *args)
        assertFalse(root.resolve("disabled/settings.gradle.xdl").readText().contains("buildScans"))
        assertFalse(root.resolve("disabled/build-logic/build.gradle.xdl").readText().contains("develocity"))
        generate("yaml", *args, "--develocity")
        assertTrue(root.resolve("yaml/settings.gradle.xdl").readText().contains("https://yaml.invalid"))
        generate("cli", *args, "--develocity-url", "https://cli.invalid")
        val settings = root.resolve("cli/settings.gradle.xdl").readText()
        assertTrue(settings.contains("https://cli.invalid"))
        assertFalse(settings.contains("https://yaml.invalid"))
        val reaction = root.resolve("cli/build-logic/src/main/kotlin/com/logic/xdl/ScanReaction.kt").readText()
        assertFalse(reaction.contains("allowUntrustedServer"))
        assertFalse(reaction.contains("accessKey"))
        file.writeText("project:\n  develocityUrl: null")
        generate("public", *args, "--develocity")
        assertTrue(root.resolve("public/settings.gradle.xdl").readText().contains("buildScans {}"))
    }

    private fun generate(name: String, vararg args: String) {
        val output = root.resolve(name)
        GenerateProjects().parse(listOf("--modules", "10", "--output-dir", output.path) + args)
        assertTrue(output.resolve("settings.gradle.xdl").isFile)
        assertFalse(output.resolve("build.gradle.kts").exists())
        assertTrue(output.resolve("gradle/wrapper/gradle-wrapper.properties").readText().contains(Gradle.supportedXdl().first().version))
    }

    @Test
    fun `validate resolved YAML and honor CLI version precedence`() {
        val file = root.resolve("versions.yaml")
        val args = arrayOf("--type", "jvm", "--versions-file", file.path)
        val xdl = args + arrayOf("--language", "xdl")
        val pin = Gradle.supportedXdl().first()
        file.writeText("gradle: ${Gradle.latest().version}")
        rejected("requires Gradle", *xdl)
        generate("override", *xdl, "--gradle", pin.version)
        file.writeText("gradle: ${pin.cliValue}")
        generate("yaml", *xdl)
        rejected("--language xdl", *args)
        for (flag in listOf("roomDatabase", "kotlinMultiplatformLibrary")) {
            file.writeText("android:\n  $flag: true")
            rejected("only available when --type android", *xdl)
        }
    }
}
