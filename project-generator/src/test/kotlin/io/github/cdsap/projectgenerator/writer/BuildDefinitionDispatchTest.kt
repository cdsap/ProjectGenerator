package io.github.cdsap.projectgenerator.writer

import io.github.cdsap.projectgenerator.ProjectNameMaps
import io.github.cdsap.projectgenerator.model.*
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.io.TempDir
import java.io.File

class BuildDefinitionDispatchTest {
    @TempDir
    lateinit var root: File

    private val nodes = listOf(ProjectGraph("module_1_1", 1, emptyList(), TypeProject.LIB, 10))
    private val names = ProjectNameMaps(mapOf(1 to "data"), mapOf("module_1_1" to "api-lib"))

    private fun writer(outputs: List<LanguageAttributes>) = ProjectWriter(
        nodes, outputs, Versions(), TypeProjectRequested.JVM, TypeOfStringResources.NORMAL,
        true, GradleWrapper(Gradle.latest()), false, "demo", names
    )

    @Test
    fun `missing XDL renderer fails before any output is created`() {
        val outputs = ProjectLayout.languageAttributes(root.path, Language.BOTH) +
            ProjectLayout.languageAttributes(root.resolve("xdl").path, Language.XDL)
        assertThrows<IllegalArgumentException> { writer(outputs).write() }
        assertTrue(root.listFiles()!!.isEmpty())
    }

    @Test
    fun `mixed outputs isolate build definitions and share the JVM source layout`() {
        val legacy = ProjectLayout.languageAttributes(root.path, Language.BOTH)
        val xdl = root.resolve("xdl")
        val outputs = legacy + ProjectLayout.languageAttributes(xdl.path, Language.XDL)
        writer(outputs).write(object : XdlBuildDefinition {
            override fun writeRoot(
                root: File,
                nodes: List<ProjectGraph>,
                versions: Versions,
                projectName: String,
                nameMaps: ProjectNameMaps
            ) {
                assertEquals(xdl, root)
                assertEquals(names, nameMaps)
                root.resolve("settings.gradle.xdl").writeText("settings {}")
            }

            override fun generateBuildFiles(node: ProjectGraph, lang: LanguageAttributes, generateUnitTests: Boolean) {
                assertEquals(xdl.path, lang.projectName)
                assertTrue(generateUnitTests)
                xdl.resolve("data/api-lib/build.gradle.xdl").writeText("jvmModule {}")
            }
        })

        legacy.forEach {
            val dir = File(it.projectName)
            assertTrue(dir.resolve("build-logic/convention/build.gradle.kts").isFile)
            assertTrue(dir.resolve("settings.${it.extension}").isFile)
            assertTrue(dir.resolve("build.${it.extension}").isFile)
            assertTrue(dir.resolve("data/api-lib/build.${it.extension}").readText().contains("awesome.kotlin.plugin"))
            assertTrue(dir.resolve("gradle/libs.versions.toml").isFile)
        }
        assertFalse(xdl.resolve("build-logic/convention").exists())
        assertFalse(xdl.resolve("gradle/libs.versions.toml").exists())
        assertFalse(xdl.resolve("build.gradle.xdl").exists())
        assertEquals("settings {}", xdl.resolve("settings.gradle.xdl").readText())
        assertEquals("jvmModule {}", xdl.resolve("data/api-lib/build.gradle.xdl").readText())
        outputs.forEach {
            val dir = File(it.projectName)
            listOf("gradlew", "gradle.properties", ".gitignore").forEach { file ->
                assertTrue(dir.resolve(file).isFile)
            }
            for (source in listOf("main", "test")) {
                val path = "data/api-lib/src/$source/kotlin/com/awesomeapp/apilib"
                assertTrue(dir.resolve(path).listFiles().orEmpty().any { file -> file.extension == "kt" })
            }
        }
    }
}
