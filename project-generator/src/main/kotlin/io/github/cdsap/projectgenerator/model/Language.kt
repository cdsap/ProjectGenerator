package io.github.cdsap.projectgenerator.model

enum class Language {
    GROOVY,
    KTS,
    BOTH,
    XDL;

    fun defaultGradle(): Gradle = if (this == XDL) Gradle.supportedXdl().first() else Gradle.latest()
}
