package io.github.cdsap.projectgenerator.generator.xdl

import io.github.cdsap.projectgenerator.ProjectNameMaps
import io.github.cdsap.projectgenerator.generator.rootproject.BuildGradle
import io.github.cdsap.projectgenerator.model.GenerationValidationException
import io.github.cdsap.projectgenerator.model.LanguageAttributes
import io.github.cdsap.projectgenerator.model.ProjectGraph
import io.github.cdsap.projectgenerator.model.Versions
import io.github.cdsap.projectgenerator.writer.XdlBuildDefinition
import java.io.File

internal class XdlJvmRenderer(private val nameMaps: ProjectNameMaps, private val develocity: Boolean = false) : XdlBuildDefinition {
    fun validate(nodes: List<ProjectGraph>, projectName: String, projectRootPath: String, versions: Versions) {
        val root = File(projectRootPath)
        if (!develocity && root.resolve("build-logic/src/main/xdl/scan.xdls").exists()) {
            throw GenerationValidationException("Existing Develocity configuration conflicts with XDL. Choose a new --output-dir.")
        }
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

    override fun writeRoot(
        root: File,
        nodes: List<ProjectGraph>,
        versions: Versions,
        projectName: String
    ) {
        writeSettings(root, nodes, versions, projectName)
        XdlJvmPluginWriter.write(root, versions, develocity)
        if (versions.additionalBuildGradleRootPlugins.isNotEmpty()) {
            val plugins = BuildGradle().additionalBuildGradlePlugins(versions).trim().prependIndent("    ")
            root.resolve("build.gradle.kts").writeText("plugins {\n$plugins\n}\n")
        }
    }

    fun writeSettings(root: File, nodes: List<ProjectGraph>, versions: Versions, projectName: String) {
        val javaVersion = versions.project.jdk.toInt()
        val content = buildString {
            appendLine("settings {")
            appendLine("""  pluginManagement { includedBuilds ["build-logic"] }""")
            appendLine("  plugins [")
            appendLine("""    { id "io.github.cdsap.generated.jvm.xdl" },""")
            versions.additionalSettingsPlugins.forEach { plugin ->
                val apply = if (plugin.apply) "" else " apply false"
                appendLine("    { id ${literal(plugin.id)} version ${literal(plugin.version)}$apply },")
            }
            appendLine("  ]")
            appendLine("  dependencyResolutionManagement { repositories [:mavenCentral] }")
            appendLine("  rootProject { name ${literal(projectName)} }")
            if (develocity) {
                val url = versions.project.develocityUrl
                val server = if (url.isBlank()) "" else " server ${literal(url)} "
                appendLine("  buildScans {$server}")
            }
            appendLine("  include [")
            nodes.forEach { appendLine("    ${literal(path(it))},") }
            appendLine("  ]")
            appendLine("  defaults [JvmDefaults { javaVersion $javaVersion }]")
            appendLine("}")
        }
        root.resolve("settings.gradle.xdl").writeText(content)
    }

    override fun generateBuildFiles(node: ProjectGraph, lang: LanguageAttributes, generateUnitTests: Boolean) {
        val module = File(lang.projectName, path(node).drop(1).replace(':', '/'))
        val content = if (node.nodes.isEmpty()) {
            "jvmModule {}\n"
        } else {
            buildString {
                appendLine("jvmModule {")
                appendLine("  projects [")
                node.nodes.forEach { appendLine("    { project ${literal(path(it))} },") }
                appendLine("  ]")
                appendLine("}")
            }
        }
        module.mkdirs()
        module.resolve("build.gradle.xdl").writeText(content)
    }

    private fun path(node: ProjectGraph): String {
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

    private fun literal(value: String): String = buildString {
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
