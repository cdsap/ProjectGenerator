package io.github.cdsap.projectgenerator.writer

import io.github.cdsap.projectgenerator.ProjectNameMaps
import io.github.cdsap.projectgenerator.model.Gradle
import io.github.cdsap.projectgenerator.model.LanguageAttributes
import io.github.cdsap.projectgenerator.model.ProjectGraph
import io.github.cdsap.projectgenerator.model.Shape
import io.github.cdsap.projectgenerator.model.TypeProjectRequested
import io.github.cdsap.projectgenerator.model.Versions
import java.io.File
import java.security.MessageDigest
import java.util.Properties

internal fun ProjectGraph.sourcePath(names: ProjectNameMaps): String {
    val layerName = names.layerNames[layer] ?: "layer_$layer"
    return "$layerName/${names.moduleNames[id] ?: id}/src"
}

internal object FixtureManifest {
    fun write(
        outputs: List<LanguageAttributes>,
        nodes: List<ProjectGraph>,
        names: ProjectNameMaps,
        requestedModules: Int,
        shape: Shape,
        versions: Versions,
        gradle: Gradle,
        type: TypeProjectRequested = TypeProjectRequested.JVM
    ) {
        val sources = nodes.map { it.sourcePath(names) }.sorted()
        val hashes = outputs.associateWith { output ->
            val root = File(output.projectName)
            val wrapper = Properties()
            root.resolve("gradle/wrapper/gradle-wrapper.properties").inputStream().use(wrapper::load)
            val distribution = wrapper.getProperty("distributionUrl").substringAfterLast('/')
            check(distribution == "gradle-${gradle.version}-bin.zip") { "Unexpected fixture distribution." }
            val graph = MessageDigest.getInstance("SHA-256").digest(root.resolve("graph.dot").readBytes())
            val files = sources.flatMap { path ->
                check(root.resolve(path).parentFile.resolve("build.${output.extension}").isFile)
                root.resolve(path).walkTopDown().filter { it.isFile }.sortedBy { it.path }.toList()
            }
            val digest = MessageDigest.getInstance("SHA-256")
            for (file in files) {
                digest.update(file.relativeTo(root).invariantSeparatorsPath.toByteArray())
                digest.update(0)
                digest.update(MessageDigest.getInstance("SHA-256").digest(file.readBytes()))
            }
            buildString {
                appendLine("shape=${shape.name.lowercase()}")
                appendLine("requested.modules=$requestedModules")
                appendLine("modules=${nodes.size}")
                appendLine("edges=${nodes.sumOf { it.nodes.size }}")
                appendLine("classes=${nodes.sumOf { it.classes }}")
                appendLine("files=${files.size}")
                appendLine("distribution=$distribution")
                appendLine("gradle=${gradle.version}")
                appendLine("jdk=${versions.project.jdk}")
                appendLine("kotlin=${versions.kotlin.kgp}")
                if (type == TypeProjectRequested.ANDROID) {
                    appendLine("agp=${versions.android.agp}")
                    appendLine("di=${versions.di.name.lowercase()}")
                }
                appendLine("junit=${versions.testing.junit4}")
                appendLine("graph.sha256=${graph.hex()}")
                appendLine("sources.sha256=${digest.digest().hex()}")
            }
        }
        check(hashes.values.distinct().size == 1) { "Fixture graphs or sources differ across formats." }
        hashes.forEach { (output, manifest) ->
            val format = if (output.extension == "gradle") "groovy" else output.extension.substringAfterLast('.')
            File(output.projectName, "fixture.properties").writeText("format=$format\n$manifest")
        }
    }

    private fun ByteArray.hex() = joinToString("") { "%02x".format(it) }
}
