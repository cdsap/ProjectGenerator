package io.github.cdsap.projectgenerator.generator.xdl

import io.github.cdsap.projectgenerator.AndroidSdkTestSupport
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import java.io.File
import java.util.concurrent.TimeUnit
import javax.xml.parsers.DocumentBuilderFactory

class XdlRoomE2EValidationTest {
    @Test
    fun `KSP2 exports Room schemas generates DAOs and executes database tests`(@TempDir root: File) {
        val base = AndroidXdlFixture.versions
        verifyRoom(root, base.copy(android = base.android.copy(roomDatabase = true)), "room-ksp2")
    }

    @Test
    fun `Hilt plus Room KSP2 generates components DAOs schemas and database tests`(@TempDir root: File) {
        val base = AndroidXdlFixture.hiltVersions
        verifyRoom(root, base.copy(android = base.android.copy(roomDatabase = true)), "room-hilt-ksp2")
        assertTrue(
            root.resolve("application/app/build/generated").walk()
                .any { it.name == "DaggerMainApplication_HiltComponents_SingletonC.java" },
        )
    }

    private fun verifyRoom(root: File, versions: io.github.cdsap.projectgenerator.model.Versions, name: String) {
        AndroidXdlFixture.write(root, versions)
        AndroidSdkTestSupport.writeLocalProperties(root)
        val log = root.resolve("$name.log")
        val process =
            ProcessBuilder(
                root.resolve("gradlew").absolutePath,
                "--no-scan",
                "--no-build-cache",
                "--max-workers=2",
                "assembleDebug",
                "testDebugUnitTest",
            ).directory(root).redirectErrorStream(true).redirectOutput(log).start()
        if (!process.waitFor(20, TimeUnit.MINUTES)) {
            process.destroyForcibly()
            error("Timed out running $name: ${log.readText().takeLast(16000)}")
        }
        assertEquals(0, process.exitValue()) { log.readText().takeLast(16000) }

        val parser = DocumentBuilderFactory.newInstance().newDocumentBuilder()
        for (module in listOf("application/app", "core/base", "model/data", "feature/screen")) {
            val build = root.resolve("$module/build")
            assertTrue(
                build.resolve("generated/ksp").walk().any {
                    it.name.endsWith("_Impl.java") || it.name.endsWith("_Impl.kt")
                },
                "No generated Room DAO implementation in $module",
            )
            assertTrue(
                root.resolve("$module/schemas").walk().any { it.extension == "json" && it.length() > 0 },
                "No exported Room schema in $module",
            )
            val results = build.resolve("test-results/testDebugUnitTest")
            val executed =
                results.walk().filter { it.name.startsWith("TEST-") && it.extension == "xml" }.sumOf { file ->
                    val suite = parser.parse(file).documentElement
                    assertEquals("0", suite.getAttribute("failures"), file.path)
                    assertEquals("0", suite.getAttribute("errors"), file.path)
                    suite.getAttribute("tests").toInt() - suite.getAttribute("skipped").toInt()
                }
            assertTrue(executed > 0, "No passing tests executed in $module")
            assertTrue(
                results.walk().any { it.name.contains("Repository") && it.extension == "xml" },
                "No generated Room database test report in $module",
            )
        }
    }
}
