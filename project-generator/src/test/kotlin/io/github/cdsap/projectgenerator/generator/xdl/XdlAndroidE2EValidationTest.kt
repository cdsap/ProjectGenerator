package io.github.cdsap.projectgenerator.generator.xdl

import io.github.cdsap.projectgenerator.model.DependencyInjection
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import java.io.File
import java.util.zip.ZipFile
import javax.xml.parsers.DocumentBuilderFactory

class XdlAndroidE2EValidationTest {
    @Test
    fun `generated Android XDL assembles app and libraries and runs tests and lint`(@TempDir root: File) {
        AndroidXdlFixture.write(root)
        verifyBuild(root)
    }

    @Test
    fun `Metro creates graphs and injects generated app and library classes`(@TempDir root: File) {
        AndroidXdlFixture.write(root, AndroidXdlFixture.versions.copy(di = DependencyInjection.METRO))
        for ((module, namespace, number) in listOf(Triple("application/app", "app", 4), Triple("feature/screen", "screen", 3))) {
            val source = root.resolve("$module/src/test/kotlin/com/awesomeapp/$namespace/MetroGraphTest.kt")
            source.parentFile.mkdirs()
            source.writeText(
                """
                package com.awesomeapp.$namespace

                import dev.zacsweers.metro.DependencyGraph
                import dev.zacsweers.metro.createGraph
                import org.junit.Assert.assertNotNull
                import org.junit.Test
                import org.junit.runner.RunWith
                import org.robolectric.RobolectricTestRunner
                import org.robolectric.annotation.Config
                ${if (namespace == "app") "import androidx.test.core.app.ApplicationProvider" else ""}

                @DependencyGraph
                interface TestGraph {
                    val viewModel: Viewmodel${number}_1
                }

                @RunWith(RobolectricTestRunner::class)
                @Config(sdk = [36])
                class MetroGraphTest {
                    @Test fun injectGeneratedViewModel() {
                        assertNotNull(createGraph<TestGraph>().viewModel)
                        ${if (namespace == "app") "assertNotNull(ApplicationProvider.getApplicationContext<MainApplication>().graph.viewModel)" else ""}
                    }
                }
                """.trimIndent()
            )
        }
        verifyBuild(root, metro = true)
    }

    private fun verifyBuild(root: File, metro: Boolean = false) {
        val log = root.resolve("android-build.log")
        val result = ProcessBuilder(
            root.resolve("gradlew").absolutePath,
            "--no-scan",
            "--max-workers=2",
            "assembleDebug",
            "testDebugUnitTest",
            "lintDebug"
        ).directory(root).redirectErrorStream(true).redirectOutput(log).start().waitFor()
        assertEquals(0, result) { log.readText().takeLast(12000) }

        val app = root.resolve("application/app/build")
        val apk = app.resolve("outputs/apk/debug").walk().single { it.extension == "apk" }
        ZipFile(apk).use { archive ->
            assertTrue((archive.getEntry("resources.arsc")?.size ?: 0) > 0, "Missing linked resources in $apk")
        }
        val library = root.resolve("feature/screen/build")
        assertTrue(library.resolve("outputs/aar").walk().any { it.name.endsWith("-debug.aar") && it.length() > 0 })

        val parser = DocumentBuilderFactory.newInstance().newDocumentBuilder()
        for (module in listOf(app, library)) {
            val lint = module.resolve("reports/lint-results-debug.xml")
            assertTrue(lint.isFile, "Missing lint report in $module")
            assertEquals("issues", parser.parse(lint).documentElement.tagName)
            val executed = module.resolve("test-results/testDebugUnitTest").walk()
                .filter { it.name.startsWith("TEST-") && it.extension == "xml" }
                .sumOf { file ->
                    val suite = parser.parse(file).documentElement
                    assertEquals("0", suite.getAttribute("failures"), file.path)
                    assertEquals("0", suite.getAttribute("errors"), file.path)
                    suite.getAttribute("tests").toInt() - suite.getAttribute("skipped").toInt()
                }
            assertTrue(executed > 0, "No Android local tests executed in $module")
            if (metro) {
                val graphTest = module.resolve("test-results/testDebugUnitTest").walk()
                    .single { it.name.endsWith(".MetroGraphTest.xml") }
                val suite = parser.parse(graphTest).documentElement
                assertEquals("1", suite.getAttribute("tests"), graphTest.path)
                assertEquals("0", suite.getAttribute("skipped"), graphTest.path)
            }
        }
    }
}
