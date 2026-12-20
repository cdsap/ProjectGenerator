package io.github.cdsap.projectgenerator.model

class GenerationValidationException(message: String) : IllegalArgumentException(message)

internal fun unsupportedXdlGradle(value: String) = GenerationValidationException(
    "XDL requires Gradle ${Gradle.supportedXdl().joinToString { it.version }}. " +
        "Requested $value. Use --gradle ${Gradle.supportedXdl().first().version}."
)

fun validateGeneration(
    language: Language,
    type: TypeProjectRequested,
    gradle: Gradle,
    versions: Versions,
    develocity: Boolean
) {
    if (language == Language.XDL) {
        if (type != TypeProjectRequested.JVM) {
            throw GenerationValidationException("XDL supports JVM only. Use --type jvm or --language kts.")
        }
        if (gradle !in Gradle.supportedXdl()) {
            throw unsupportedXdlGradle(gradle.version)
        }
        if (develocity || versions.project.develocityUrl.isNotBlank()) {
            throw GenerationValidationException("Develocity is unavailable for XDL. Use --language kts or remove Develocity settings.")
        }
    } else if (gradle in Gradle.supportedXdl()) {
        throw GenerationValidationException("Gradle ${gradle.version} requires --language xdl. Choose a stable Gradle version.")
    }
    if (type == TypeProjectRequested.JVM && versions.android.roomDatabase) {
        throw GenerationValidationException("--room-database is only available when --type android.")
    }
    if (type == TypeProjectRequested.JVM && versions.android.kotlinMultiplatformLibrary) {
        throw GenerationValidationException("--android-kotlin-multiplatform-library is only available when --type android.")
    }
}
