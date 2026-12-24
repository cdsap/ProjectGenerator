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

internal fun validateAndroidXdlRoom(versions: Versions, develocity: Boolean) {
    val expectedJdk = if (versions.di == DependencyInjection.HILT) "23" else "21"
    if (versions.android.room != "2.8.5" || versions.android.agp != "9.5.3" ||
        versions.kotlin.kgp != "2.5.0" || versions.kotlin.ksp != "2.3.4" ||
        versions.kotlin.kotlinProcessor.processor != Processor.KSP2 || versions.project.jdk != expectedJdk
    ) {
        throw GenerationValidationException(
            "Android XDL Room requires Room 2.8.5, KSP2 2.3.4, AGP 9.5.3, Kotlin 2.5.0 and " +
                "project.jdk $expectedJdk for --di ${versions.di.name.lowercase()}. KSP1 and KAPT remain disabled."
        )
    }
    if (versions.di !in setOf(DependencyInjection.NONE, DependencyInjection.HILT) ||
        versions.android.kotlinMultiplatformLibrary || develocity || versions.project.develocityUrl.isNotBlank() ||
        versions.additionalSettingsPlugins.isNotEmpty() || versions.additionalBuildGradleRootPlugins.isNotEmpty()
    ) {
        throw GenerationValidationException(
            "Android XDL Room supports only --di none or --di hilt, no KMP or Develocity, and empty additional plugin lists."
        )
    }
}

internal fun validateAndroidAllBaseline(versions: Versions, develocity: Boolean) {
    if (versions.di != DependencyInjection.NONE || versions.android.roomDatabase ||
        versions.android.kotlinMultiplatformLibrary || versions.kotlin.kotlinProcessor.processor != Processor.KSP2
    ) {
        throw GenerationValidationException(
            "Android --language all requires --di none, no Room or KMP, and default processor settings."
        )
    }
    if (versions.android.agp != "9.5.3") {
        throw GenerationValidationException("Android --language all requires AGP 9.5.3.")
    }
    if (versions.additionalBuildGradleRootPlugins.isNotEmpty() || versions.additionalSettingsPlugins.isNotEmpty()) {
        throw GenerationValidationException(
            "Disable additional plugins for the Android --language all baseline."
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
            if (language == Language.ALL) {
                validateAndroidAllBaseline(versions, develocity)
            } else {
                if (versions.android.kotlinMultiplatformLibrary && versions.di != DependencyInjection.NONE) {
                    throw GenerationValidationException("Android XDL KMP libraries require --di none.")
                }
                when (versions.di) {
                    DependencyInjection.HILT -> {
                        validateAndroidXdlHilt(versions, develocity)
                        if (versions.android.roomDatabase) validateAndroidXdlRoom(versions, develocity)
                    }
                    DependencyInjection.METRO, DependencyInjection.NONE -> {
                        validateAndroidXdlMetro(versions)
                        if (versions.android.roomDatabase) {
                            validateAndroidXdlRoom(versions, develocity)
                        }
                        if (versions.android.kotlinMultiplatformLibrary && versions.project.jdk != "21") {
                            throw GenerationValidationException("Android XDL KMP libraries require the verified JDK 21 toolchain.")
                        }
                        if (develocity && versions.di != DependencyInjection.NONE) {
                            throw GenerationValidationException("Android XDL does not support Develocity.")
                        }
                        if (versions.additionalSettingsPlugins.isNotEmpty() ||
                            versions.additionalBuildGradleRootPlugins.isNotEmpty()
                        ) {
                            throw GenerationValidationException(
                                "Set additionalSettingsPlugins: [] and additionalBuildGradleRootPlugins: [] in your Android XDL versions file."
                            )
                        }
                    }
                    else -> throw GenerationValidationException(
                        "Android XDL supports only the verified --di none, --di hilt and --di metro profiles. " +
                            "Use --language kts for other profiles."
                    )
                }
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

internal fun validateAndroidXdlHilt(versions: Versions, develocity: Boolean) {
    if (versions.kotlin.kotlinProcessor.processor != Processor.KSP2 || versions.kotlin.ksp != "2.3.4" ||
        versions.android.hilt != "2.60.1" || versions.android.hiltAandroidx != "1.4.0" ||
        versions.android.agp != "9.5.3" || versions.kotlin.kgp != "2.5.0" || versions.project.jdk != "23" ||
        versions.kotlin.kotlinTest != "2.5.0" || versions.testing.junit4 != "4.13.2"
    ) {
        throw GenerationValidationException(
            "Android XDL Hilt requires KSP2 2.3.4, Hilt 2.60.1, AndroidX Hilt 1.4.0, AGP 9.5.3, " +
                "Kotlin/kotlinTest 2.5.0, JUnit 4.13.2 and JDK 23. Other combinations are unverified; use --language kts."
        )
    }
    if (versions.android.kotlinMultiplatformLibrary || develocity ||
        versions.project.develocityUrl.isNotBlank() || versions.additionalSettingsPlugins.isNotEmpty() ||
        versions.additionalBuildGradleRootPlugins.isNotEmpty()
    ) {
        throw GenerationValidationException(
            "Android XDL Hilt requires no KMP or Develocity and empty additionalSettingsPlugins " +
                "and additionalBuildGradleRootPlugins in YAML. Use --language kts for other profiles."
        )
    }
}
