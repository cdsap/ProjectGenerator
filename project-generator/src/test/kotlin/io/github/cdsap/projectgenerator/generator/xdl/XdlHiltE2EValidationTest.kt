package io.github.cdsap.projectgenerator.generator.xdl

import io.github.cdsap.projectgenerator.AndroidSdkTestSupport
import org.junit.jupiter.api.Assertions.assertDoesNotThrow
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import java.io.File
import javax.xml.parsers.DocumentBuilderFactory

class XdlHiltE2EValidationTest {
    @Test
    fun `KSP2 and Hilt plugin assembles components and injects library binding`(
        @TempDir root: File,
    ) {
        AndroidXdlFixture.write(root, AndroidXdlFixture.hiltVersions)
        assertDoesNotThrow { AndroidSdkTestSupport.writeLocalProperties(root) }
        val app = root.resolve("application/app")
        app.resolve("src/main/kotlin/com/awesomeapp/app/LibraryEntryPoint.kt").apply {
            parentFile.mkdirs()
            writeText(
                """
                package com.awesomeapp.app

                import com.awesomeapp.screen.Usecase3_5
                import dagger.hilt.EntryPoint
                import dagger.hilt.InstallIn
                import dagger.hilt.components.SingletonComponent

                @EntryPoint
                @InstallIn(SingletonComponent::class)
                interface LibraryEntryPoint {
                    fun useCase(): Usecase3_5
                }
                """.trimIndent(),
            )
        }
        app.resolve("src/test/kotlin/com/awesomeapp/app/HiltInjectionTest.kt").apply {
            parentFile.mkdirs()
            writeText(
                """
                package com.awesomeapp.app

                import dagger.hilt.android.EntryPointAccessors
                import kotlinx.coroutines.flow.first
                import kotlinx.coroutines.runBlocking
                import org.junit.Assert.assertEquals
                import org.junit.Test
                import org.junit.runner.RunWith
                import org.robolectric.RobolectricTestRunner
                import org.robolectric.RuntimeEnvironment
                import org.robolectric.annotation.Config

                @RunWith(RobolectricTestRunner::class)
                @Config(application = MainApplication::class, sdk = [34])
                class HiltInjectionTest {
                    @Test
                    fun injectsGeneratedLibraryUseCase() = runBlocking {
                        val entryPoint = EntryPointAccessors.fromApplication(
                            RuntimeEnvironment.getApplication(), LibraryEntryPoint::class.java
                        )
                        assertEquals("Data from Usecase3_5 UseCase", entryPoint.useCase()().first())
                    }
                }
                """.trimIndent(),
            )
        }
        val log = root.resolve("hilt-ksp2-build.log")
        val process =
            ProcessBuilder(
                root.resolve("gradlew").absolutePath,
                "--no-scan",
                "--max-workers=2",
                "assembleDebug",
                "testDebugUnitTest",
            ).directory(root).redirectErrorStream(true).redirectOutput(log)
        process.environment()["ANDROID_USER_HOME"] = root.resolve(".android").absolutePath
        assertEquals(0, process.start().waitFor()) {
            log
                .readLines()
                .filterNot { it.trimStart().startsWith("at ") }
                .joinToString("\n")
                .takeLast(16000)
        }

        assertTrue(app.resolve("build/outputs/apk/debug").walk().any { it.extension == "apk" && it.length() > 0 })
        for (path in listOf("core/base", "model/data", "feature/screen")) {
            val build = root.resolve("$path/build")
            assertTrue(build.resolve("outputs/aar").walk().any { it.name.endsWith("-debug.aar") && it.length() > 0 })
            assertTrue(build.resolve("generated/ksp").walk().any { it.extension == "java" && it.length() > 0 })
        }
        assertTrue(app.resolve("build/generated").walk().any { it.name == "DaggerMainApplication_HiltComponents_SingletonC.java" })
        val parser = DocumentBuilderFactory.newInstance().newDocumentBuilder()
        for (path in listOf("application/app", "core/base", "model/data", "feature/screen")) {
            val executed =
                root
                    .resolve("$path/build/test-results/testDebugUnitTest")
                    .walk()
                    .filter { it.name.startsWith("TEST-") && it.extension == "xml" }
                    .sumOf {
                        val suite = parser.parse(it).documentElement
                        assertEquals("0", suite.getAttribute("failures"), path)
                        assertEquals("0", suite.getAttribute("errors"), path)
                        suite.getAttribute("tests").toInt() - suite.getAttribute("skipped").toInt()
                    }
            assertTrue(executed > 0, "No local tests executed in $path")
            println("$path: $executed passing local tests")
        }
        val report = app.resolve("build/test-results/testDebugUnitTest/TEST-com.awesomeapp.app.HiltInjectionTest.xml")
        assertTrue(report.isFile, "Hilt injection test report is missing")
        val suite = parser.parse(report).documentElement
        assertEquals("1", suite.getAttribute("tests"))
        for (attribute in listOf("failures", "errors", "skipped")) {
            assertEquals("0", suite.getAttribute(attribute), attribute)
        }
    }
}
