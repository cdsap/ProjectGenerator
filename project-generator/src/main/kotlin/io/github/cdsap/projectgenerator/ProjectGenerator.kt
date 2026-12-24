package io.github.cdsap.projectgenerator

import io.github.cdsap.projectgenerator.generator.xdl.XdlAndroidRenderer
import io.github.cdsap.projectgenerator.generator.xdl.XdlJvmRenderer
import io.github.cdsap.projectgenerator.model.*
import io.github.cdsap.projectgenerator.writer.FixtureManifest
import io.github.cdsap.projectgenerator.writer.GradleWrapper
import io.github.cdsap.projectgenerator.writer.GraphWriter
import io.github.cdsap.projectgenerator.writer.ProjectWriter
import io.github.cdsap.projectgenerator.writer.isXdl
import java.io.File

class ProjectGenerator(
    private val modules: Int,
    private val shape: Shape,
    private val language: Language = Language.KTS,
    private val typeOfProjectRequested: TypeProjectRequested = TypeProjectRequested.ANDROID,
    private val classesPerModule: ClassesPerModule = ClassesPerModule(type = ClassesPerModuleType.FIXED, classes = 10),
    private val versions: Versions = Versions(),
    private val typeOfStringResources: TypeOfStringResources = TypeOfStringResources.NORMAL,
    private val layers: Int,
    private val generateUnitTest: Boolean = false,
    private val gradle: GradleWrapper = GradleWrapper(language.defaultGradle()),
    private val projectRootPath: String = ProjectLayout.defaultRootPath("generated_project", language),
    private val develocity: Boolean = false,
    private val layerNames: List<String> = DefaultNames.layerNames,
    private val moduleNameParts: List<String> = DefaultNames.moduleNames,
    private val projectName: String
) {

    fun write() {
        validateGeneration(language, typeOfProjectRequested, gradle.gradle, versions, develocity)

        println("Creating project $projectName in $projectRootPath")
        println("Calculating layer Distribution")

        val distributions = LayerDistribution(modules, layers).get(shape)
        println("Generating Project Dependency Graph")
        val nodes = ProjectGraphGenerator(
            if (shape == Shape.FLAT) 1 else layers,
            distributions,
            typeOfProjectRequested,
            classesPerModule
        ).generate()

        val nameMaps = ProjectNameMappingFactory.create(
            layers = layers,
            nodes = nodes,
            layerNames = layerNames,
            moduleNameParts = moduleNameParts
        )
        val projectLanguageAttributes = ProjectLayout.languageAttributes(projectRootPath, language)
        if (language == Language.ALL) {
            for (output in projectLanguageAttributes) {
                val dir = File(output.projectName)
                if (dir.exists() && dir.list()?.isEmpty() != true) {
                    throw GenerationValidationException("Matched fixtures require empty output directories. Choose a new --output-dir.")
                }
            }
        }
        val xdl = if (language.includesXdl) {
            val xdlRoot = projectLanguageAttributes.single { it.isXdl }.projectName
            val renderer = if (typeOfProjectRequested == TypeProjectRequested.ANDROID) {
                XdlAndroidRenderer(nameMaps, develocity)
            } else {
                XdlJvmRenderer(nameMaps, develocity)
            }
            renderer.also { it.validate(nodes, projectName, xdlRoot, versions) }
        } else null
        NameMappings.configure(nameMaps)

        ProjectWriter(
            nodes,
            projectLanguageAttributes,
            versions,
            typeOfProjectRequested,
            typeOfStringResources,
            generateUnitTest,
            gradle,
            develocity,
            projectName,
            nameMaps
        ).write(xdl)
        projectLanguageAttributes.forEach { attributes ->
            GraphWriter(nodes, attributes.projectName, nameMaps).write()
        }
        if (language == Language.ALL) {
            FixtureManifest.write(projectLanguageAttributes, nodes, nameMaps, modules, shape, versions, gradle.gradle, typeOfProjectRequested)
        }
        println("Project created in ${if (language == Language.ALL) projectRootPath else projectLanguageAttributes.first().projectName}")
    }
}
