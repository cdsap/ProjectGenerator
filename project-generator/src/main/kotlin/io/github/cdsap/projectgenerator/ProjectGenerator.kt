package io.github.cdsap.projectgenerator

import io.github.cdsap.projectgenerator.model.*
import io.github.cdsap.projectgenerator.writer.GradleWrapper
import io.github.cdsap.projectgenerator.writer.GraphWriter
import io.github.cdsap.projectgenerator.writer.ProjectWriter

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
        if (language == Language.XDL) {
            throw GenerationValidationException("XDL generation is not available yet. Use --language kts or groovy.")
        }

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
        NameMappings.configure(nameMaps)

        val projectLanguageAttributes = ProjectLayout.languageAttributes(projectRootPath, language)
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
        ).write()
        projectLanguageAttributes.forEach { attributes ->
            GraphWriter(nodes, attributes.projectName, nameMaps).write()
        }
        println("Project created in ${projectLanguageAttributes.first().projectName}")
    }
}
