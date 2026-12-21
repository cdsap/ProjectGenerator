package io.github.cdsap.projectgenerator.generator.xdl

import io.github.cdsap.projectgenerator.ProjectNameMaps
import io.github.cdsap.projectgenerator.generator.rootproject.BuildGradle
import io.github.cdsap.projectgenerator.model.GenerationValidationException
import io.github.cdsap.projectgenerator.model.LanguageAttributes
import io.github.cdsap.projectgenerator.model.ProjectGraph
import io.github.cdsap.projectgenerator.model.Versions
import java.io.File

internal class XdlJvmRenderer(nameMaps: ProjectNameMaps, private val develocity: Boolean = false) : XdlRenderer(nameMaps) {
    override fun validate(nodes: List<ProjectGraph>, projectName: String, projectRootPath: String, versions: Versions) {
        super.validate(nodes, projectName, projectRootPath, versions)
        if (!develocity && File(projectRootPath, "build-logic/src/main/xdl/scan.xdls").exists()) {
            throw GenerationValidationException("Existing Develocity configuration conflicts with XDL. Choose a new --output-dir.")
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
}
