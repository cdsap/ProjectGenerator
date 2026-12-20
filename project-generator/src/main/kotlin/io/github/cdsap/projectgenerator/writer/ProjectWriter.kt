package io.github.cdsap.projectgenerator.writer

import io.github.cdsap.projectgenerator.NameMappings
import io.github.cdsap.projectgenerator.generator.xdl.XdlAndroidRenderer
import io.github.cdsap.projectgenerator.ProjectNameMaps
import io.github.cdsap.projectgenerator.generator.rootproject.BuildGradle
import io.github.cdsap.projectgenerator.generator.rootproject.GradleProperties
import io.github.cdsap.projectgenerator.generator.rootproject.SettingsGradle
import io.github.cdsap.projectgenerator.generator.extension.projectFile
import io.github.cdsap.projectgenerator.generator.rootproject.Gitignore
import io.github.cdsap.projectgenerator.generator.toml.AndroidToml
import io.github.cdsap.projectgenerator.model.Gradle
import io.github.cdsap.projectgenerator.model.LanguageAttributes
import io.github.cdsap.projectgenerator.model.ProjectGraph
import io.github.cdsap.projectgenerator.model.TypeOfStringResources
import io.github.cdsap.projectgenerator.model.TypeProjectRequested
import io.github.cdsap.projectgenerator.model.Versions
import kotlinx.coroutines.runBlocking
import java.io.File

class ProjectWriter(
    private val nodes: List<ProjectGraph>,
    private val languages: List<LanguageAttributes>,
    private val versions: Versions,
    private val typeOfProjectRequested: TypeProjectRequested,
    private val typeOfStringResources: TypeOfStringResources,
    private val generateUnitTest: Boolean,
    private val gradle: GradleWrapper,
    private val develocity: Boolean,
    private val projectName: String,
    private val nameMaps: ProjectNameMaps
) {
    fun write() = write(null)

    internal fun write(xdl: XdlBuildDefinition?) {
        val (declarative, conventional) = languages.partition { it.isXdl }
        if (declarative.isNotEmpty()) {
            requireNotNull(xdl) { "XDL build definition is required." }
            if (typeOfProjectRequested == TypeProjectRequested.ANDROID) {
                require(xdl is XdlAndroidRenderer) { "Android XDL requires an Android build definition." }
                require(gradle.gradle in Gradle.supportedXdl()) {
                    "Android XDL requires an experimental Gradle wrapper."
                }
                require(!develocity) { "Android XDL does not support Develocity." }
                declarative.forEach { xdl.validate(nodes, projectName, it.projectName, versions) }
            }
        }

        NameMappings.configure(nameMaps)
        if (conventional.isNotEmpty()) {
            println("Creating Convention Plugin files")
            ConventionPluginWriter(conventional, versions, typeOfProjectRequested).write()
        }
        println("Creating Modules files")
        runBlocking {
            when (typeOfProjectRequested) {
                TypeProjectRequested.ANDROID -> AndroidModulesWriter(
                    nodes,
                    languages,
                    typeOfStringResources,
                    generateUnitTest,
                    versions,
                    versions.di,
                    nameMaps
                ).write(xdl)

                TypeProjectRequested.JVM -> JvmModulesWriter(
                    nodes,
                    languages,
                    generateUnitTest,
                    versions,
                    nameMaps
                ).write(xdl)
            }
        }

        println("Creating Project files")
        createGradleProperties(languages)
        createGitignore(languages)
        copyGradleWrapper(gradle, languages)
        if (conventional.isNotEmpty()) {
            createToml(conventional)
            writeSettingsGradle(nodes, conventional, versions, develocity, projectName)
            createProjectBuildGradle(conventional)
        }
        declarative.forEach {
            requireNotNull(xdl).writeRoot(File(it.projectName), nodes, versions, projectName)
        }
        normalizeKotlinFiles(languages)
    }

    private fun createGitignore(languages: List<LanguageAttributes>) {
        val gitIgnore = Gitignore().get()
        languages.forEach {
            File("${it.projectName}/.gitignore").projectFile(gitIgnore)
        }
    }

    private fun createToml(languages: List<LanguageAttributes>) {
        val toml = AndroidToml().toml(versions)
        languages.forEach {
            File("${it.projectName}/gradle/libs.versions.toml").projectFile(toml)
        }
    }

    private fun copyGradleWrapper(gradle: GradleWrapper, languages: List<LanguageAttributes>) {
        languages.forEach {
            gradle.installGradleVersion(it.projectName)
        }
    }

    private fun createProjectBuildGradle(
        languages: List<LanguageAttributes>
    ) {
        val plugins = if (typeOfProjectRequested == TypeProjectRequested.JVM) BuildGradle().getJvm(versions)
        else BuildGradle().getAndroid(versions, versions.di)
        languages.forEach {
            File("${it.projectName}/build.${it.extension}").projectFile(plugins)
        }
    }

    private fun writeSettingsGradle(
        nodes: List<ProjectGraph>,
        languages: List<LanguageAttributes>,
        versions: Versions,
        develocity: Boolean,
        projectName: String
    ) {
        val modulePaths = nodes.map { node ->
            val layerName = nameMaps.layerNames[node.layer] ?: "layer_${node.layer}"
            val moduleName = nameMaps.moduleNames[node.id] ?: node.id
            "$layerName:$moduleName"
        }
        val settingsGradleContent = SettingsGradle().get(versions, develocity, projectName, modulePaths)
        languages.forEach {
            File("${it.projectName}/settings.${it.extension}").projectFile(settingsGradleContent)
        }
    }

    private fun createGradleProperties(languages: List<LanguageAttributes>) {
        val gradleProperties = GradleProperties().get(versions, gradle.gradle)
        languages.forEach {
            File("${it.projectName}/gradle.properties").projectFile(gradleProperties)
        }
    }

    private fun normalizeKotlinFiles(languages: List<LanguageAttributes>) {
        languages.forEach { language ->
            File(language.projectName).walkTopDown()
                .filter { it.isFile && it.extension in setOf("kt", "kts") }
                .forEach { file ->
                    val lines = file.readLines().map(String::trimEnd).dropLastWhile(String::isEmpty)
                    file.writeText(lines.joinToString(separator = "\n", postfix = "\n"))
                }
        }
    }
}
