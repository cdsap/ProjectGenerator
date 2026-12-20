package io.github.cdsap.projectgenerator.model

enum class Language {
    GROOVY,
    KTS,
    BOTH,
    XDL,
    ALL;

    val includesXdl: Boolean
        get() = this == XDL || this == ALL

    fun defaultGradle(): Gradle = if (includesXdl) Gradle.supportedXdl().first() else Gradle.latest()
}
