package io.github.cdsap.projectgenerator.generator.xdl

import io.github.cdsap.projectgenerator.model.Versions
import java.io.File

internal object XdlJvmPluginWriter {
    private val templates = listOf(
        "settings.gradle.xdl",
        "build.gradle.xdl",
        "src/main/xdl/io.github.cdsap.generated.jvm.xdl.xdl",
        "src/main/xdl/jvm.xdls",
        "src/main/kotlin/com/logic/xdl/JvmReaction.kt"
    )

    fun write(root: File, versions: Versions, develocity: Boolean = false) {
        val kgp = version(versions.kotlin.kgp)
        val kotlinTest = version(versions.kotlin.kotlinTest)
        val buildLogic = root.resolve("build-logic")
        val scanTemplates = listOf("src/main/xdl/scan.xdls", "src/main/kotlin/com/logic/xdl/ScanReaction.kt")
        val dependencies = if (develocity) {
            val dv = version(versions.project.develocity)
            val ccud = version(versions.project.ccud)
            ", \"com.gradle:develocity-gradle-plugin:$dv\", \"com.gradle:common-custom-user-data-gradle-plugin:$ccud\""
        } else ""
        val files = if (develocity) templates + scanTemplates else templates
        files.forEach { path ->
            val resource = "/xdl/jvm/build-logic/$path"
            val template = checkNotNull(javaClass.getResourceAsStream(resource)) { "Missing template: $resource" }
                .bufferedReader().use { it.readText() }
            val file = buildLogic.resolve(path)
            file.parentFile.mkdirs()
            file.writeText(
                template.replace("@kgp@", kgp).replace("@kotlinTest@", kotlinTest)
                    .replace("@scanDependencies@", dependencies)
                    .replace("@scanReaction@", if (develocity) ", :com.logic.xdl.ScanReaction" else "")
            )
        }
    }

    private fun version(value: String): String {
        require(value.matches(Regex("[A-Za-z0-9._+-]+"))) { "Invalid XDL dependency version: $value" }
        return value
    }
}
