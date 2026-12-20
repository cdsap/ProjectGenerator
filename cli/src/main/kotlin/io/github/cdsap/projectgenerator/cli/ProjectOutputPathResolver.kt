package io.github.cdsap.projectgenerator.cli

import io.github.cdsap.projectgenerator.model.Language
import io.github.cdsap.projectgenerator.model.ProjectLayout

object ProjectOutputPathResolver {
    fun defaultRootPath(outputDir: String?, language: Language, projectName: String): String =
        outputDir ?: ProjectLayout.defaultRootPath(projectName, language)
}
