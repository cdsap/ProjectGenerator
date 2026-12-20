package io.github.cdsap.projectgenerator.model

data class Gradle(val version: String) {

    val cliValue: String
        get() = "gradle_${version.replace('.', '_')}"

    val legacyEnumName: String
        get() = cliValue.uppercase()

    val resourceZipName: String
        get() {
            val name = "${cliValue.lowercase()}.zip"
            return if (this in supportedXdl()) "xdl/$name" else name
        }

    companion object {
        private val supportedVersions by lazy { loadVersions("supported-gradle-versions.txt") }
        private val xdlVersions by lazy { loadVersions("supported-xdl-gradle-versions.txt") }

        private fun loadVersions(resource: String): List<Gradle> {
            val stream = requireNotNull(Gradle::class.java.classLoader.getResourceAsStream(resource)) {
                "Missing resource: $resource"
            }
            return stream.bufferedReader().useLines { lines ->
                lines
                    .map(String::trim)
                    .filter { it.isNotEmpty() && !it.startsWith("#") }
                    .map(::Gradle)
                    .toList()
            }
        }

        private val supportedLookup: Map<String, Gradle> by lazy {
            supportedVersions.flatMap { gradle ->
                listOf(
                    gradle.version.lowercase() to gradle,
                    gradle.cliValue.lowercase() to gradle,
                    gradle.legacyEnumName.lowercase() to gradle
                )
            }.toMap()
        }

        fun supported(): List<Gradle> = supportedVersions

        fun supportedXdl(): List<Gradle> = xdlVersions

        fun fromXdlValue(value: String): Gradle = supportedXdl().firstOrNull {
            it.version == value || it.cliValue.equals(value, ignoreCase = true)
        } ?: throw IllegalArgumentException(
            "Unknown XDL Gradle version: $value. Supported versions: ${supportedXdl().joinToString { it.version }}"
        )

        fun latest(): Gradle = supported().first()

        fun oldest(): Gradle = supported().last()

        fun supportedCliChoices(): List<String> = supported().flatMap { listOf(it.cliValue, it.version) }

        fun supportedDisplayValues(): String = supported().joinToString(", ") { "${it.cliValue} (${it.version})" }

        fun isSupportedValue(value: String): Boolean = supportedLookup.containsKey(value.lowercase())

        fun fromValue(value: String): Gradle {
            return supportedLookup[value.lowercase()]
                ?: throw IllegalArgumentException(
                    "Unknown Gradle version: $value. Supported versions: ${supportedDisplayValues()}"
                )
        }
    }
}
