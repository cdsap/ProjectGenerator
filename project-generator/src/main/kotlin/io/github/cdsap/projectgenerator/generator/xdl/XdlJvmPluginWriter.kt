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

    fun write(root: File, versions: Versions) {
        val kgp = version(versions.kotlin.kgp)
        val kotlinTest = version(versions.kotlin.kotlinTest)
        val buildLogic = root.resolve("build-logic")
        templates.forEach { path ->
            val resource = "/xdl/jvm/build-logic/$path"
            val template = checkNotNull(javaClass.getResourceAsStream(resource)) { "Missing template: $resource" }
                .bufferedReader().use { it.readText() }
            val file = buildLogic.resolve(path)
            file.parentFile.mkdirs()
            file.writeText(template.replace("@kgp@", kgp).replace("@kotlinTest@", kotlinTest))
        }
    }

    private fun version(value: String): String {
        require(value.matches(Regex("[A-Za-z0-9._+-]+"))) { "Invalid XDL Kotlin dependency version: $value" }
        return value
    }
}
