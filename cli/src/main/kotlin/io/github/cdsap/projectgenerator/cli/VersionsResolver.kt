package io.github.cdsap.projectgenerator.cli

import io.github.cdsap.projectgenerator.model.DependencyInjection
import io.github.cdsap.projectgenerator.model.GenerationValidationException
import io.github.cdsap.projectgenerator.model.Gradle
import io.github.cdsap.projectgenerator.model.Language
import io.github.cdsap.projectgenerator.model.Versions
import io.github.cdsap.projectgenerator.model.VersionsFile

// CLI-only: false / null means "do not override" so --versions-file values stay intact.
// dependencyInjection is always taken from the CLI (Clikt always supplies a value).
data class VersionsOverrides(
    val dependencyInjection: DependencyInjection,
    val develocityUrl: String?,
    val roomDatabase: Boolean,
    val kotlinMultiplatformLibrary: Boolean
) {
    fun applyTo(base: Versions): Versions {
        var androidConfig = base.android
        if (roomDatabase) {
            androidConfig = androidConfig.copy(roomDatabase = true)
        }
        if (kotlinMultiplatformLibrary) {
            androidConfig = androidConfig.copy(kotlinMultiplatformLibrary = true)
        }
        val withAndroidFlags = base.copy(android = androidConfig, di = dependencyInjection)
        return if (develocityUrl != null) {
            withAndroidFlags.copy(project = withAndroidFlags.project.copy(develocityUrl = develocityUrl))
        } else {
            withAndroidFlags
        }
    }
}

object VersionsResolver {
    fun resolve(
        fileVersions: VersionsFile?,
        overrides: VersionsOverrides
    ): Versions {
        val base = fileVersions?.resolve() ?: Versions()
        return overrides.applyTo(base)
    }

    fun resolveGradle(
        cliGradle: String?,
        fileVersions: VersionsFile?,
        language: Language = Language.KTS
    ): Gradle = cliGradle?.let { parseGradle(it, language) }
        ?: fileVersions?.gradle
        ?: language.defaultGradle()

    internal fun parseGradle(value: String, language: Language): Gradle {
        if (Gradle.isSupportedValue(value)) return Gradle.fromValue(value)
        if (language == Language.XDL) return Gradle.fromXdlValue(value)
        throw GenerationValidationException(
            "Unknown Gradle version: $value. Supported versions: ${Gradle.supportedDisplayValues()}. " +
                "Experimental versions require --language xdl."
        )
    }
}
