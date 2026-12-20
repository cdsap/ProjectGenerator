package io.github.cdsap.projectgenerator

import io.github.cdsap.projectgenerator.model.GenerationValidationException
import io.github.cdsap.projectgenerator.model.Gradle
import io.github.cdsap.projectgenerator.model.Language
import io.github.cdsap.projectgenerator.model.LanguageAttributes
import io.github.cdsap.projectgenerator.model.ProjectLayout
import io.github.cdsap.projectgenerator.model.Shape
import io.github.cdsap.projectgenerator.model.TypeProjectRequested
import io.github.cdsap.projectgenerator.writer.GradleWrapper
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.io.TempDir
import java.io.File

class XdlPreflightTest {
    @Test
    fun `XDL defaults select a dedicated directory and wrapper`() {
        assertEquals("projects_generated/demo/project_xdl", ProjectLayout.defaultRootPath("demo", Language.XDL))
        assertEquals(
            listOf(LanguageAttributes("gradle.xdl", "custom")),
            ProjectLayout.languageAttributes("custom", Language.XDL)
        )
        assertEquals(Gradle.supportedXdl().first(), Language.XDL.defaultGradle())
        assertEquals(Gradle.latest(), Language.KTS.defaultGradle())
    }

    @Test
    fun `all shapes generate declarative JVM modules with the shared layout`(@TempDir root: File) {
        Shape.entries.forEach { shape ->
            val output = root.resolve(shape.name)
            ProjectGenerator(
                modules = 10,
                layers = 3,
                shape = shape,
                language = Language.XDL,
                typeOfProjectRequested = TypeProjectRequested.JVM,
                projectName = "demo",
                projectRootPath = output.path
            ).write()
            assertTrue(output.resolve("settings.gradle.xdl").isFile)
            assertTrue(output.resolve("graph.dot").isFile)
            assertTrue(output.resolve("build-logic/build.gradle.xdl").isFile)
            assertTrue(output.resolve("build.gradle.kts").readText().contains("com.autonomousapps.dependency-analysis"))
            assertFalse(output.resolve("settings.gradle.kts").exists())
            val modules = output.walk().filter { it.name == "build.gradle.xdl" && it.parentFile.name != "build-logic" }
            assertEquals(LayerDistribution(10, 3).get(shape).sum() + 1, modules.count(), shape.name)
        }
    }

    @Test
    fun `library rejects incompatible wrappers before writing`(@TempDir root: File) {
        val output = root.resolve("custom")
        val incompatible = assertThrows<GenerationValidationException> {
            ProjectGenerator(
                modules = 10,
                layers = 3,
                shape = Shape.RECTANGLE,
                language = Language.XDL,
                typeOfProjectRequested = TypeProjectRequested.JVM,
                gradle = GradleWrapper(Gradle.latest()),
                projectName = "demo",
                projectRootPath = output.path
            ).write()
        }
        assertTrue(incompatible.message.orEmpty().contains(Gradle.latest().version))
        assertFalse(output.exists())
    }
}
