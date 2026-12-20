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
    fun `XDL validates capabilities before writing`() {
        rejected("--type jvm", "--language", "xdl")
        val jvm = arrayOf("--type", "jvm", "--language", "xdl")
        rejected("Develocity", *jvm, "--develocity")
        rejected("Develocity", *jvm, "--develocity-url", "https://example.org")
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
        file.writeText("project:\n  develocityUrl: https://example.org")
        rejected("Develocity", *args)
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
