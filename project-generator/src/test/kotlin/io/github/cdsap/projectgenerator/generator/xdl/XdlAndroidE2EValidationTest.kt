package io.github.cdsap.projectgenerator.generator.xdl

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import java.io.File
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
        assertTrue(app.resolve("outputs/apk/debug").walk().any { it.extension == "apk" && it.length() > 0 })
        val library = root.resolve("feature/screen/build")
        assertTrue(library.resolve("outputs/aar").walk().any { it.name.endsWith("-debug.aar") && it.length() > 0 })

        val parser = DocumentBuilderFactory.newInstance().newDocumentBuilder()
        for (module in listOf(app, library)) {
            val executed = module.resolve("test-results/testDebugUnitTest").walk()
                .filter { it.name.startsWith("TEST-") && it.extension == "xml" }
                .sumOf { file ->
                    val suite = parser.parse(file).documentElement
                    suite.getAttribute("tests").toInt() - suite.getAttribute("skipped").toInt()
                }
            assertTrue(executed > 0, "No Android local tests executed in $module")
        }
    }
}
