package io.github.cdsap.projectgenerator.model

object ProjectLayout {
    fun defaultRootPath(projectName: String, language: Language): String {
        val root = "projects_generated/$projectName"
        return when (language) {
            Language.BOTH, Language.ALL -> root
            else -> "$root/project_${language.name.lowercase()}"
        }
    }

    fun languageAttributes(rootPath: String, language: Language): List<LanguageAttributes> {
        return when (language) {
            Language.KTS -> listOf(
                LanguageAttributes("gradle.kts", rootPath)
            )

            Language.GROOVY -> listOf(
                LanguageAttributes("gradle", rootPath)
            )

            Language.XDL -> listOf(LanguageAttributes("gradle.xdl", rootPath))

            Language.ALL -> languageAttributes(rootPath, Language.BOTH) +
                languageAttributes("$rootPath/project_xdl", Language.XDL)

            Language.BOTH -> listOf(
                LanguageAttributes("gradle", "$rootPath/project_groovy"),
                LanguageAttributes("gradle.kts", "$rootPath/project_kts")
            )
        }
    }
}
