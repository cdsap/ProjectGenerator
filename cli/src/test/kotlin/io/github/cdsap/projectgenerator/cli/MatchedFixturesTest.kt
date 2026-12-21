package io.github.cdsap.projectgenerator.cli

import com.github.ajalt.clikt.core.UsageError
import com.github.ajalt.clikt.core.parse
import io.github.cdsap.projectgenerator.model.Gradle
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.io.TempDir
import java.io.File

class MatchedFixturesTest {
    @TempDir
    lateinit var root: File

    private fun generate(vararg options: String) {
        GenerateProjects().parse(
            listOf("--modules", "6", "--layers", "3", "--language", "all", "--output-dir", root.path) + options
        )
    }

    @Test
    fun `all shares one random workload with byte identical tests and sources`() {
        generate("--type", "jvm", "--classes-module-type", "random", "--classes-module", "18", "--generate-unit-test")
        val outputs = listOf("kts", "groovy", "xdl").map { root.resolve("project_$it") }
        val reference = outputs.first()
        val expected = sources(reference)
        assertTrue(expected.keys.any { "/src/test/" in it })
        assertTrue(expected.keys.any { "/src/main/" in it })
        val manifests = outputs.map { output ->
            assertEquals(expected, sources(output))
            assertEquals(reference.resolve("graph.dot").readText(), output.resolve("graph.dot").readText())
            val manifest = output.resolve("fixture.properties").readLines()
            assertEquals("format=${output.name.removePrefix("project_")}", manifest.first())
            assertTrue("gradle=${Gradle.supportedXdl().first().version}" in manifest)
            assertTrue(manifest.any { it.matches(Regex("sources.sha256=[0-9a-f]{64}")) })
            manifest.drop(1)
        }
        assertEquals(1, manifests.distinct().size)
    }

    private fun sources(output: File) = output.walkTopDown()
        .filter { it.isFile && it.extension == "kt" && !it.startsWith(output.resolve("build-logic")) }
        .associate { it.relativeTo(output).path to it.readText() }

    @Test
    fun `both keeps exactly the two legacy outputs without comparison manifests`() {
        GenerateProjects().parse(
            listOf("--type", "jvm", "--modules", "6", "--language", "both", "--output-dir", root.path)
        )
        assertEquals(setOf("project_kts", "project_groovy"), root.list()!!.toSet())
        assertFalse(root.walkTopDown().any { it.name == "fixture.properties" })
    }

    @Test
    fun `incompatible requests or stale siblings fail before writes`() {
        assertThrows<UsageError> { generate() }
        assertThrows<UsageError> { generate("--type", "jvm", "--gradle", Gradle.latest().version) }
        assertTrue(root.listFiles()!!.isEmpty())
        val stale = root.resolve("project_xdl")
        stale.mkdir()
        stale.resolve("old.txt").writeText("keep")
        assertThrows<UsageError> { generate("--type", "jvm") }
        assertFalse(root.resolve("project_groovy").exists())
        assertEquals("keep", stale.resolve("old.txt").readText())
    }
}
