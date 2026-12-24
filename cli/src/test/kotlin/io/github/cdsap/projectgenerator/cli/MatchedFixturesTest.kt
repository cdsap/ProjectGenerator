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

    private fun androidVersionsFile(extra: String = ""): File {
        val file = root.resolve("android-xdl.yaml")
        file.writeText(
            """
            project:
              jdk: "21"
            additionalSettingsPlugins: []
            additionalBuildGradleRootPlugins: []
            $extra
            """.trimIndent()
        )
        return file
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

    @Test
    fun `android all shares one random workload with identical sources resources manifests and tests`() {
        val versionsFile = androidVersionsFile()
        val output = root.resolve("android-comparison")
        GenerateProjects().parse(
            listOf(
                "--modules", "6",
                "--layers", "3",
                "--language", "all",
                "--type", "android",
                "--di", "none",
                "--classes-module-type", "random",
                "--classes-module", "18",
                "--generate-unit-test",
                "--versions-file", versionsFile.path,
                "--output-dir", output.path
            )
        )
        val outputs = listOf("kts", "groovy", "xdl").map { output.resolve("project_$it") }
        val reference = outputs.first()
        val expected = moduleSrcFiles(reference)
        assertTrue(expected.keys.any { "/src/test/" in it })
        assertTrue(expected.keys.any { it.endsWith("/src/main/AndroidManifest.xml") })
        assertTrue(expected.keys.any { "/src/main/res/" in it })
        val manifests = outputs.map { variant ->
            assertEquals(expected, moduleSrcFiles(variant))
            assertEquals(reference.resolve("graph.dot").readText(), variant.resolve("graph.dot").readText())
            assertTrue(variant.resolve("gradle/wrapper/gradle-wrapper.properties").isFile)
            val manifest = variant.resolve("fixture.properties").readLines()
            assertEquals("format=${variant.name.removePrefix("project_")}", manifest.first())
            assertTrue("gradle=${Gradle.supportedXdl().first().version}" in manifest)
            assertTrue("agp=9.5.3" in manifest)
            assertTrue("di=none" in manifest)
            assertTrue("jdk=21" in manifest)
            assertTrue(manifest.any { it.matches(Regex("sources.sha256=[0-9a-f]{64}")) })
            manifest.drop(1)
        }
        assertEquals(1, manifests.distinct().size)
    }

    @Test
    fun `android all supports develocity url with identical sources and build scan config`() {
        val versionsFile = androidVersionsFile()
        val output = root.resolve("android-dv")
        val url = "https://solutions.develocity.cloud/"
        GenerateProjects().parse(
            listOf(
                "--modules", "6",
                "--layers", "3",
                "--language", "all",
                "--type", "android",
                "--di", "none",
                "--develocity-url", url,
                "--versions-file", versionsFile.path,
                "--output-dir", output.path
            )
        )
        assertTrue(output.resolve("project_kts/settings.gradle.kts").readText().contains(url))
        assertTrue(output.resolve("project_groovy/settings.gradle").readText().contains(url))
        val xdlSettings = output.resolve("project_xdl/settings.gradle.xdl").readText()
        assertTrue(xdlSettings.contains("""buildScans { server "$url" }"""))
        assertTrue(output.resolve("project_xdl/build-logic/src/main/xdl/scan.xdls").isFile)
        assertTrue(output.resolve("project_xdl/build-logic/src/main/kotlin/com/logic/xdl/ScanReaction.kt").isFile)
        assertTrue(output.resolve("project_xdl/build-logic/build.gradle.xdl").readText().contains("com.gradle:develocity-gradle-plugin:"))
        assertTrue(output.resolve("project_xdl/build-logic/src/main/xdl/io.github.cdsap.generated.android.xdl.xdl").readText().contains(":com.logic.xdl.ScanReaction"))
        val manifests = listOf("kts", "groovy", "xdl").map {
            output.resolve("project_$it/fixture.properties").readLines().drop(1)
        }
        assertEquals(1, manifests.distinct().size)
    }

    @Test
    fun `android all rejects unsupported profiles before writing`() {
        val output = root.resolve("rejected")
        val validFile = androidVersionsFile()
        fun parse(vararg args: String) {
            GenerateProjects().parse(
                listOf("--modules", "6", "--layers", "3", "--output-dir", output.path) + args
            )
        }
        val base = arrayOf("--language", "all", "--type", "android", "--versions-file", validFile.path)
        assertThrows<UsageError> { parse(*base, "--di", "hilt") }
        assertThrows<UsageError> { parse(*base, "--di", "metro") }
        assertThrows<UsageError> { parse(*base, "--di", "none", "--room-database") }
        assertThrows<UsageError> { parse(*base, "--di", "none", "--android-kotlin-multiplatform-library") }
        assertThrows<UsageError> { parse(*base, "--di", "none", "--develocity-url", "http://example.invalid") }
        assertThrows<UsageError> { parse(*base, "--di", "none", "--gradle", Gradle.latest().version) }
        val badAgp = root.resolve("bad-agp.yaml").apply {
            writeText(
                """
                project:
                  jdk: "21"
                android:
                  agp: "8.13.0"
                additionalSettingsPlugins: []
                additionalBuildGradleRootPlugins: []
                """.trimIndent()
            )
        }
        assertThrows<UsageError> {
            parse("--language", "all", "--type", "android", "--di", "none", "--versions-file", badAgp.path)
        }
        assertThrows<UsageError> {
            parse("--language", "all", "--type", "android", "--di", "none")
        }
        val extraPlugins = root.resolve("extra-plugins.yaml").apply {
            writeText(
                """
                project:
                  jdk: "21"
                additionalSettingsPlugins:
                  - id: com.fueledbycaffeine.spotlight
                    version: "1.8.0"
                """.trimIndent()
            )
        }
        assertThrows<UsageError> {
            parse("--language", "all", "--type", "android", "--di", "none", "--versions-file", extraPlugins.path)
        }
        assertFalse(output.exists())
    }

    private fun moduleSrcFiles(output: File) = output.walkTopDown()
        .filter {
            it.isFile &&
                !it.startsWith(output.resolve("build-logic")) &&
                it.relativeTo(output).invariantSeparatorsPath.contains("/src/")
        }
        .associate { it.relativeTo(output).invariantSeparatorsPath to it.readBytes().toList() }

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
