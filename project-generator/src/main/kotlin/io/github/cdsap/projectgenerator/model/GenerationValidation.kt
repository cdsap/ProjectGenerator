package io.github.cdsap.projectgenerator.model

class GenerationValidationException(message: String) : IllegalArgumentException(message)

internal fun unsupportedXdlGradle(value: String) = GenerationValidationException(
    "XDL requires Gradle ${Gradle.supportedXdl().joinToString { it.version }}. " +
        "Requested $value. Use --gradle ${Gradle.supportedXdl().first().version}."
)

internal fun validateAndroidXdlMetro(versions: Versions) {
    if (versions.di == DependencyInjection.METRO &&
        (versions.android.metro != "1.6.1" || versions.android.metroPlugin != "1.6.1" ||
            versions.android.agp != "9.5.3" || versions.kotlin.kgp != "2.5.0" || versions.project.jdk != "21")
    ) {
        throw GenerationValidationException(
            "Android XDL Metro requires runtime and plugin 1.6.1, AGP 9.5.3, Kotlin 2.5.0 and project.jdk 21. " +
                "Other combinations have no SDK-backed E2E evidence."
        )
    }
}

fun validateGeneration(
    language: Language,
    type: TypeProjectRequested,
    gradle: Gradle,
    versions: Versions,
    develocity: Boolean
) {
    if (language.includesXdl) {
        if (type != TypeProjectRequested.JVM && language == Language.ALL) {
            throw GenerationValidationException("--language all supports JVM only. Use --type jvm or --language kts.")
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
        if (type == TypeProjectRequested.ANDROID) {
            validateAndroidXdlMetro(versions)
            if (versions.di == DependencyInjection.HILT || versions.android.roomDatabase ||
                versions.android.kotlinMultiplatformLibrary
            ) {
                throw GenerationValidationException("Android XDL requires --di none or --di metro without Room or KMP. For JVM use --type jvm.")
            }
            if (develocity) throw GenerationValidationException("Android XDL does not support Develocity.")
            if (versions.additionalSettingsPlugins.isNotEmpty() || versions.additionalBuildGradleRootPlugins.isNotEmpty()) {
                throw GenerationValidationException(
                    "Set additionalSettingsPlugins: [] and additionalBuildGradleRootPlugins: [] in your Android XDL versions file."
                )
            }
        }
        val defaults = Versions()
        if (versions.additionalBuildGradleRootPlugins.size > 1 || versions.additionalSettingsPlugins.size > 1 ||
            versions.additionalBuildGradleRootPlugins.any { it.copy(apply = true) !in defaults.additionalBuildGradleRootPlugins } ||
            versions.additionalSettingsPlugins.any { it.copy(apply = true) !in defaults.additionalSettingsPlugins }
        ) {
            throw GenerationValidationException(
                "XDL supports only the default plugins. Set additionalSettingsPlugins: [] and " +
                    "additionalBuildGradleRootPlugins: [] in your versions file or use --language kts."
            )
        }
        if (develocity) {
            val project = versions.project
            if (project.develocity != "4.6.2" || project.ccud !in setOf("2.2", "2.8.0")) {
                throw GenerationValidationException("XDL requires Develocity 4.6.2 and CCUD 2.2 or 2.8.0.")
            }
            if (project.develocityUrl.isNotBlank()) {
                val uri = runCatching { java.net.URI(project.develocityUrl) }.getOrNull()
                if (uri?.scheme != "https" || uri.host == null || uri.userInfo != null || uri.query != null || uri.fragment != null) {
                    throw GenerationValidationException("Provide an HTTPS Develocity server URL without credentials, query or fragment.")
                }
            }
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
