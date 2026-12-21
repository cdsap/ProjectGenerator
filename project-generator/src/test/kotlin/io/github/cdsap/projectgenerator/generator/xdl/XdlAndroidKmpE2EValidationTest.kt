package io.github.cdsap.projectgenerator.generator.xdl

import io.github.cdsap.projectgenerator.AndroidSdkTestSupport
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import java.io.File
import java.util.concurrent.TimeUnit
import java.util.zip.ZipFile
import java.util.zip.ZipInputStream
import javax.xml.parsers.DocumentBuilderFactory

class XdlAndroidKmpE2EValidationTest {
    @Test
    fun `KMP androidMain resources and consumer assemble before host tests execute`(@TempDir root: File) {
        val versions = AndroidXdlFixture.versions
        AndroidXdlFixture.write(root, versions.copy(android = versions.android.copy(kotlinMultiplatformLibrary = true)))
        AndroidSdkTestSupport.writeLocalProperties(root)
        val modules = listOf("core/base", "model/data", "feature/screen")
        run(root, "assembly", ":application:app:assembleDebug", *modules.map { ":${it.replace('/', ':')}:assemble" }.toTypedArray())
        val app = root.resolve("application/app/build")
        ZipFile(app.resolve("outputs/apk/debug").walk().single { it.extension == "apk" }).use { apk ->
            assertTrue((apk.getEntry("resources.arsc")?.size ?: 0) > 0)
        }
        modules.forEach { module ->
            val build = root.resolve("$module/build")
            val aar = build.resolve("outputs/aar").walk().single { it.extension == "aar" }
            ZipFile(aar).use { archive ->
                assertTrue(archive.entries().asSequence().any { it.name.startsWith("res/values/") }, aar.path)
                val classes = archive.getEntry("classes.jar")
                assertTrue(classes != null, "Missing androidMain classes in $aar")
                ZipInputStream(archive.getInputStream(classes)).use { jar ->
                    assertTrue(
                        generateSequence { jar.nextEntry }.any {
                            it.name.startsWith("com/awesomeapp/") && it.name.endsWith(".class") &&
                                it.name.substringAfterLast('/') != "R.class" && !it.name.substringAfterLast('/').startsWith("R$")
                        },
                        "Missing compiled androidMain sources in $aar"
                    )
                }
            }
            assertFalse(build.resolve("test-results/testAndroidHostTest").exists(), "Assembly ran host tests for $module")
        }
        run(root, "host-tests", *modules.map { ":${it.replace('/', ':')}:testAndroidHostTest" }.toTypedArray())
        val parser = DocumentBuilderFactory.newInstance().newDocumentBuilder()
        modules.forEach { module ->
            val executed = root.resolve("$module/build/test-results/testAndroidHostTest").walk()
                .filter { it.name.startsWith("TEST-") && it.extension == "xml" }
                .sumOf { file ->
                    val suite = parser.parse(file).documentElement
                    assertEquals("0", suite.getAttribute("failures"), file.path)
                    assertEquals("0", suite.getAttribute("errors"), file.path)
                    suite.getAttribute("tests").toInt() - suite.getAttribute("skipped").toInt()
                }
            assertTrue(executed > 0, "No passing KMP host tests executed in $module")
            println("KMP host tests: $module: $executed passed, zero failures or errors")
        }
    }

    private fun run(root: File, name: String, vararg tasks: String) {
        val log = root.resolve("$name.log")
        val process = ProcessBuilder(
            listOf(root.resolve("gradlew").absolutePath, "--no-scan", "--no-build-cache", "--max-workers=2") + tasks
        ).directory(root).redirectErrorStream(true).redirectOutput(log).start()
        if (!process.waitFor(15, TimeUnit.MINUTES)) {
            process.destroyForcibly()
            error("Timed out running $name: ${log.readText().takeLast(12000)}")
        }
        assertEquals(0, process.exitValue()) { log.readText().takeLast(12000) }
    }
}
