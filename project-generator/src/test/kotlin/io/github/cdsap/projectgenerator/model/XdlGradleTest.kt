package io.github.cdsap.projectgenerator.model

import io.github.cdsap.projectgenerator.writer.GradleWrapper
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import java.io.File
import java.util.Properties

class XdlGradleTest {
    private val pin = Gradle("9.10.0-milestone-2")

    @Test
    fun `XDL lookup accepts only pinned distributions`() {
        assertEquals(pin, Gradle.supportedXdl().first())
        assertEquals(pin, Gradle.fromXdlValue(pin.version))
        assertEquals(pin, Gradle.fromXdlValue(pin.cliValue))
        assertThrows(IllegalArgumentException::class.java) { Gradle.fromXdlValue(Gradle.latest().version) }
        assertThrows(IllegalArgumentException::class.java) { Gradle.fromXdlValue("9.10.0-milestone-3") }
    }

    @Test
    fun `experimental wrapper is isolated from stable selection`() {
        assertFalse(Gradle.supported().contains(pin))
        assertFalse(Gradle.isSupportedValue(pin.version))
        assertThrows(IllegalArgumentException::class.java) { Gradle.fromValue(pin.version) }
        assertEquals(Gradle.supported().first(), Gradle.latest())
    }

    @Test
    fun `installed wrapper pins the verified distribution`(@TempDir output: File) {
        GradleWrapper(pin).installGradleVersion(output.path)

        assertTrue(output.resolve("gradlew").canExecute())
        assertTrue(output.resolve("gradlew.bat").isFile)
        assertTrue(output.resolve("gradle/wrapper/gradle-wrapper.jar").length() > 0)
        val properties = Properties()
        output.resolve("gradle/wrapper/gradle-wrapper.properties").inputStream().use(properties::load)
        assertEquals(
            "https://services.gradle.org/distributions/gradle-${pin.version}-bin.zip",
            properties.getProperty("distributionUrl")
        )
        assertEquals(
            "09b8d0b93a05563cf80b2ae86dfe285c7b6ae7cfb0dd3db400ebba5c7f20f83d",
            properties.getProperty("distributionSha256Sum")
        )
    }
}
