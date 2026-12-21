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
