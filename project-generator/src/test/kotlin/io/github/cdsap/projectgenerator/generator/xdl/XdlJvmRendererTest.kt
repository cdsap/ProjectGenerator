package io.github.cdsap.projectgenerator.generator.xdl

import io.github.cdsap.projectgenerator.LayerDistribution
import io.github.cdsap.projectgenerator.ProjectGraphGenerator
import io.github.cdsap.projectgenerator.ProjectNameMaps
import io.github.cdsap.projectgenerator.model.AdditionalPlugin
import io.github.cdsap.projectgenerator.model.ClassesPerModule
import io.github.cdsap.projectgenerator.model.LanguageAttributes
import io.github.cdsap.projectgenerator.model.Project
import io.github.cdsap.projectgenerator.model.ProjectGraph
import io.github.cdsap.projectgenerator.model.Shape
import io.github.cdsap.projectgenerator.model.TypeProject
import io.github.cdsap.projectgenerator.model.TypeProjectRequested
import io.github.cdsap.projectgenerator.model.Versions
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.io.TempDir
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource
import java.io.File
import kotlin.random.Random

class XdlJvmRendererTest {
    @TempDir
    lateinit var root: File

    private val leaf = ProjectGraph("leaf", 0, emptyList(), TypeProject.LIB, 10)
    private val middle = ProjectGraph("middle", 1, listOf(leaf), TypeProject.LIB, 10)
    private val app = ProjectGraph("entry", 2, listOf(middle), TypeProject.APPLICATION, 10)
    private val maps = ProjectNameMaps(mapOf(0 to "libs", 2 to "app"), mapOf("leaf" to "nested-lib", "entry" to "app"))
    private val renderer = XdlJvmRenderer(maps)

    @Test
    fun `settings include every path and encode plugin requests and root name`() {
        val versions = Versions(
            project = Project(jdk = "21"),
            additionalSettingsPlugins = listOf(AdditionalPlugin("test.plugin", "1.2", false))
        )
        renderer.writeSettings(root, listOf(leaf, middle, app), versions, "héllo\"\\\n")
        assertEquals(
            """
            settings {
              pluginManagement { includedBuilds ["build-logic"] }
              plugins [
                { id "io.github.cdsap.generated.jvm.xdl" },
                { id "test.plugin" version "1.2" apply false },
              ]
              dependencyResolutionManagement { repositories [:mavenCentral] }
              rootProject { name "héllo\"\\\n" }
              include [
                ":libs:nested-lib",
                ":layer_1:middle",
                ":app:app",
              ]
              defaults [JvmDefaults { javaVersion 21 }]
            }
            """.trimIndent() + "\n",
            root.resolve("settings.gradle.xdl").readText()
        )
    }

    @Test
    fun `application and library emit direct dependencies only`() {
        val lang = LanguageAttributes("gradle.xdl", root.path)
        listOf(leaf, middle, app).forEach { renderer.generateBuildFiles(it, lang, true) }
        assertEquals("jvmModule {}\n", root.resolve("libs/nested-lib/build.gradle.xdl").readText())
        assertEquals(
            "jvmModule {\n  projects [\n    { project \":libs:nested-lib\" },\n  ]\n}\n",
            root.resolve("layer_1/middle/build.gradle.xdl").readText()
        )
        assertEquals(
            "jvmModule {\n  projects [\n    { project \":layer_1:middle\" },\n  ]\n}\n",
            root.resolve("app/app/build.gradle.xdl").readText()
        )
    }

    @ParameterizedTest
    @EnumSource(Shape::class)
    fun `all graph paths and direct edges are preserved`(shape: Shape) {
        val nodes = ProjectGraphGenerator(
            if (shape == Shape.FLAT) 1 else 4,
            LayerDistribution(30, 4).get(shape),
            TypeProjectRequested.JVM,
            ClassesPerModule(classes = 10),
            Random(42)
        ).generate()
        val renderer = XdlJvmRenderer(ProjectNameMaps(emptyMap(), emptyMap()))
        val lang = LanguageAttributes("gradle.xdl", root.path)
        renderer.writeSettings(root, nodes, Versions(), "demo")
        val settings = root.resolve("settings.gradle.xdl").readLines()
        assertEquals(
            nodes.map { "    \":layer_${it.layer}:${it.id}\"," },
            settings.filter { it.startsWith("    \":") }
        )
        nodes.forEach { node ->
            renderer.generateBuildFiles(node, lang, false)
            val build = root.resolve("layer_${node.layer}/${node.id}/build.gradle.xdl")
            assertEquals(
                node.nodes.map { "    { project \":layer_${it.layer}:${it.id}\" }," },
                build.readLines().filter { "project " in it }
            )
        }
    }

    @Test
    fun `invalid path segments fail before writing settings`() {
        listOf("..", "a/b", "a:b", "a\\b", "").forEach { name ->
            val invalid = XdlJvmRenderer(maps.copy(layerNames = mapOf(0 to name)))
            assertThrows<IllegalArgumentException> {
                invalid.writeSettings(root, listOf(leaf), Versions(), "sample")
            }
        }
        assertFalse(root.resolve("settings.gradle.xdl").exists())
    }
}
