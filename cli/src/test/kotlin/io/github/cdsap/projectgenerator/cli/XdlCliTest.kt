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
        rejected("--type jvm", "--type", "android", "--language", "all", "--di", "none")
    }

    @Test
    fun `Android XDL rejects unsupported CLI and YAML profiles before writing`() {
        val android = arrayOf("--type", "android", "--language", "xdl")
        rejected("--di none", *android, "--di", "hilt")
        val file = root.resolve("versions.yaml")
        file.writeText("android:\n  roomDatabase: true")
        rejected("--di none", *android, "--di", "none", "--versions-file", file.path)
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
            "Room" to "android:\n  roomDatabase: true\n"
        )
        for ((reason, override) in unsupported) {
            val profile = base.substringAfter("  jdk: '21'\n") +
                (if (override.startsWith("project:")) "" else "project:\n  jdk: '21'\n") + override
            file.writeText(profile)
            rejected(reason, *args, flag)
            val yaml = if (override.startsWith("android:")) {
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
    fun `XDL validates capabilities before writing`() {
        rejected("--type jvm", "--language", "xdl")
        val jvm = arrayOf("--type", "jvm", "--language", "xdl")
        rejected("HTTPS", *jvm, "--develocity-url", "http://example.invalid")
        rejected("HTTPS", *jvm, "--develocity-url", "https://user@example.invalid")
        rejected("requires Gradle", *jvm, "--gradle", Gradle.latest().version)
        rejected("requires Gradle", *jvm, "--gradle", "9.10.0-milestone-99")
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
