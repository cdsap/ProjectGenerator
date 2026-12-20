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
    fun `XDL validates capabilities before the renderer guard`() {
        rejected("--type jvm", "--language", "xdl")
        val jvm = arrayOf("--type", "jvm", "--language", "xdl")
        rejected("XDL generation is not available", *jvm)
        rejected("Develocity", *jvm, "--develocity")
        rejected("Develocity", *jvm, "--develocity-url", "https://example.org")
        rejected("requires Gradle", *jvm, "--gradle", Gradle.latest().version)
        rejected("requires Gradle", *jvm, "--gradle", "9.10.0-milestone-99")
    }

    @Test
    fun `validate resolved YAML and honor CLI version precedence`() {
        val file = root.resolve("versions.yaml")
        val args = arrayOf("--type", "jvm", "--versions-file", file.path)
        val xdl = args + arrayOf("--language", "xdl")
        val pin = Gradle.supportedXdl().first()
        file.writeText("gradle: ${Gradle.latest().version}")
        rejected("requires Gradle", *xdl)
        rejected("XDL generation is not available", *xdl, "--gradle", pin.version)
        file.writeText("gradle: ${pin.cliValue}")
        rejected("XDL generation is not available", *xdl)
        rejected("--language xdl", *args)
        for (flag in listOf("roomDatabase", "kotlinMultiplatformLibrary")) {
            file.writeText("android:\n  $flag: true")
            rejected("only available when --type android", *xdl)
        }
    }
}
