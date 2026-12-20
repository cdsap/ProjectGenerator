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
        if (versions.project.jdk !in setOf("21", "23") ||
            versions.kotlin.kgp != "2.5.0" || versions.kotlin.kotlinTest != "2.5.0" ||
            versions.testing.junit4 != "4.13.2"
        ) {
            throw GenerationValidationException(
                "XDL requires project.jdk 21 or 23, Kotlin and kotlinTest 2.5.0, and JUnit 4.13.2. " +
                    "Remove incompatible YAML overrides or use --language kts."
            )
        }
        val defaults = Versions()
        if (versions.additionalBuildGradleRootPlugins.any { it !in defaults.additionalBuildGradleRootPlugins } ||
            versions.additionalSettingsPlugins.any { it !in defaults.additionalSettingsPlugins }
        ) {
            throw GenerationValidationException(
                "XDL supports only the default plugins. Set additionalSettingsPlugins: [] and " +
                    "additionalBuildGradleRootPlugins: [] in your versions file or use --language kts."
            )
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
