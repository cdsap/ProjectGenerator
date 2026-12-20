package io.github.cdsap.projectgenerator.writer

import io.github.cdsap.projectgenerator.ProjectNameMaps
import io.github.cdsap.projectgenerator.generator.BuildFilesGenerator
import io.github.cdsap.projectgenerator.model.LanguageAttributes
import io.github.cdsap.projectgenerator.model.ProjectGraph
import io.github.cdsap.projectgenerator.model.Versions
import java.io.File

internal val LanguageAttributes.isXdl: Boolean
    get() = extension == "gradle.xdl"

internal interface XdlBuildDefinition : BuildFilesGenerator {
    fun writeRoot(
        root: File,
        nodes: List<ProjectGraph>,
        versions: Versions,
        projectName: String,
        nameMaps: ProjectNameMaps
    )
}
