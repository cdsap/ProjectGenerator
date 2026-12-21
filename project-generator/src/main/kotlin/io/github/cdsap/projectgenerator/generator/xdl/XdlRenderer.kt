package io.github.cdsap.projectgenerator.generator.xdl

import io.github.cdsap.projectgenerator.ProjectNameMaps
import io.github.cdsap.projectgenerator.model.GenerationValidationException
import io.github.cdsap.projectgenerator.model.ProjectGraph
import io.github.cdsap.projectgenerator.model.Versions
import io.github.cdsap.projectgenerator.writer.XdlBuildDefinition
import java.io.File

internal abstract class XdlRenderer(private val nameMaps: ProjectNameMaps) : XdlBuildDefinition {
    open fun validate(nodes: List<ProjectGraph>, projectName: String, projectRootPath: String, versions: Versions) {
        val root = File(projectRootPath)
        val conflicts = listOf("settings.gradle", "settings.gradle.kts", "build.gradle", "build.gradle.xdl")
        val mixedRoot = versions.additionalBuildGradleRootPlugins.isNotEmpty() && root.resolve("settings.gradle.xdl").isFile
        if (conflicts.any { root.resolve(it).exists() } || (!mixedRoot && root.resolve("build.gradle.kts").exists())) {
            throw GenerationValidationException("Existing Gradle scripts conflict with XDL. Choose a new --output-dir.")
        }
        try {
            segment(projectName)
            val paths = nodes.map(::path)
            require(paths.distinct().size == paths.size) { "XDL module paths must be unique." }
        } catch (error: IllegalArgumentException) {
            throw GenerationValidationException(error.message ?: "Invalid XDL project path.")
        }
    }

    protected fun path(node: ProjectGraph): String {
        val layer = nameMaps.layerNames[node.layer] ?: "layer_${node.layer}"
        val module = nameMaps.moduleNames[node.id] ?: node.id
        return ":${segment(layer)}:${segment(module)}"
    }

    private fun segment(value: String): String {
        require(value.isNotBlank() && !value.startsWith('.') && !value.endsWith('.') &&
            value.none { it.isISOControl() || it in "/\\:<>\"?*|" }
        ) { "Invalid Gradle project path segment: $value" }
        return value
    }

    protected fun literal(value: String): String = buildString {
        append('"')
        value.forEach {
            when (it) {
                '\\' -> append("\\\\")
                '"' -> append("\\\"")
                '\n' -> append("\\n")
                '\r' -> append("\\r")
                '\t' -> append("\\t")
                else -> {
                    require(!it.isISOControl()) { "Invalid control character in XDL string" }
                    append(it)
                }
            }
        }
        append('"')
    }
}
