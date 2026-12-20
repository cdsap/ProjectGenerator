package io.github.cdsap.projectgenerator.generator.test

import io.github.cdsap.projectgenerator.DefaultTestVersions.Companion.LATEST_GRADLE
import io.github.cdsap.projectgenerator.NameMappings
import io.github.cdsap.projectgenerator.ProjectNameMaps
import io.github.cdsap.projectgenerator.generator.classes.GenerateDictionaryAndroid
import io.github.cdsap.projectgenerator.model.*
import io.github.cdsap.projectgenerator.writer.GradleWrapper
import io.github.cdsap.projectgenerator.writer.ProjectWriter
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import java.io.File
import java.util.concurrent.CopyOnWriteArrayList

class TestGeneratorAndroidTest {
    @TempDir
    lateinit var tempDir: File

    @Test
    fun `generates Android test file for a module with expected content`() {
        val node = ProjectGraph(
            id = "module_1_1",
            layer = 1,
            type = TypeProject.ANDROID_LIB,
            nodes = emptyList(),
            classes = 1
        )
        val projectWriter = ProjectWriter(
            listOf(node),
            listOf(LanguageAttributes(projectName = tempDir.path + "/", extension = "gradle.kts")),
            Versions(),
            TypeProjectRequested.ANDROID,
            TypeOfStringResources.NORMAL,
            true, // generateUnitTest
            GradleWrapper(LATEST_GRADLE),
            false,
            "",
            ProjectNameMaps(emptyMap(), emptyMap())
        )
        projectWriter.write()
        val testFile = File(tempDir, "${NameMappings.layerName(1)}/module_1_1/src/test/kotlin/com/awesomeapp/module_1_1/Viewmodel1_1Test.kt")
        assertTrue(testFile.exists(), "Test file should be generated")
        val content = testFile.readText()
        assertTrue(content.contains("class Viewmodel1_1Test"), "Test class should be present")
    }

    @Test
    fun `viewmodel test references its declared repository and repository dependencies`() {
        val moduleDefinition = ModuleClassDefinitionAndroid(
            moduleId = "analytics",
            layer = 23,
            moduleNumber = 23,
            classes = listOf(
                ClassDefinitionAndroid(
                    type = ClassTypeAndroid.VIEWMODEL,
                    index = 1,
                    dependencies = mutableListOf(
                        ClassDependencyAndroid(ClassTypeAndroid.REPOSITORY, "order-history"),
                        ClassDependencyAndroid(ClassTypeAndroid.REPOSITORY, "analytics")
                    )
                )
            )
        )
        val classesDictionary = mutableMapOf(
            "analytics" to CopyOnWriteArrayList(
                listOf(
                    GenerateDictionaryAndroid(
                        "Repository23_5",
                        ClassTypeAndroid.REPOSITORY,
                        5,
                        listOf(ClassDependencyAndroid(ClassTypeAndroid.MODEL, "profile"))
                    )
                )
            ),
            "order-history" to CopyOnWriteArrayList(
                listOf(
                    GenerateDictionaryAndroid("UnrelatedApi12_4", ClassTypeAndroid.API, 4, emptyList()),
                    GenerateDictionaryAndroid(
                        "Repository12_5",
                        ClassTypeAndroid.REPOSITORY,
                        5,
                        listOf(
                            ClassDependencyAndroid(ClassTypeAndroid.API, "profile"),
                            ClassDependencyAndroid(ClassTypeAndroid.API, "identity")
                        )
                    )
                )
            ),
            "profile" to CopyOnWriteArrayList(
                listOf(
                    GenerateDictionaryAndroid("Model8_5", ClassTypeAndroid.MODEL, 5, emptyList()),
                    GenerateDictionaryAndroid("Api8_6", ClassTypeAndroid.API, 6, emptyList())
                )
            ),
            "identity" to CopyOnWriteArrayList(
                listOf(GenerateDictionaryAndroid("Api4_6", ClassTypeAndroid.API, 6, emptyList()))
            )
        )

        TestGeneratorAndroidLegacy().generate(moduleDefinition, tempDir.path, classesDictionary)

        val testFile = File(
            tempDir,
            "${NameMappings.layerName(23)}/analytics/src/test/kotlin/com/awesomeapp/analytics/Viewmodel23_1Test.kt"
        )
        val content = testFile.readText()
        assertTrue(content.contains("import com.awesomeapp.orderhistory.Repository12_5"))
        assertTrue(content.contains("private lateinit var repository0: Repository12_5"))
        assertTrue(content.contains("repository0 = Repository12_5(com.awesomeapp.profile.Api8_6(), com.awesomeapp.identity.Api4_6())"))
        assertTrue(content.contains("repository1 = Repository23_5(com.awesomeapp.profile.Model8_5())"))
        assertTrue(content.filterNot { it.isWhitespace() }.contains("viewModel=Viewmodel23_1(repository0,repository1)"))
    }
}
