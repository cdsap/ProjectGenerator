package io.github.cdsap.projectgenerator.generator.xdl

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
        }
    }
}
