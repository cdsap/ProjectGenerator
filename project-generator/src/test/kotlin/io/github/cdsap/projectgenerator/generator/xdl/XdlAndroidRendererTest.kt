package io.github.cdsap.projectgenerator.generator.xdl

import io.github.cdsap.projectgenerator.ProjectNameMaps
import io.github.cdsap.projectgenerator.model.*
import io.github.cdsap.projectgenerator.writer.GradleWrapper
import io.github.cdsap.projectgenerator.writer.ProjectWriter
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.io.TempDir
import java.io.File

internal object AndroidXdlFixture {
    val versions = Versions(
        di = DependencyInjection.NONE,
        project = Project(jdk = "21"),
        additionalBuildGradleRootPlugins = emptyList(),
        additionalSettingsPlugins = emptyList()
    )
    val metroVersions = versions.copy(di = DependencyInjection.METRO)
    val hiltVersions = versions.copy(di = DependencyInjection.HILT, project = versions.project.copy(jdk = "23"))
    private val leaf = ProjectGraph("module_0_1", 0, emptyList(), TypeProject.ANDROID_LIB, 10)
    private val mid = ProjectGraph("module_1_2", 1, listOf(leaf), TypeProject.ANDROID_LIB, 10)
    private val top = ProjectGraph("module_2_3", 2, listOf(mid), TypeProject.ANDROID_LIB, 10)
    private val app = ProjectGraph("module_3_4", 3, listOf(top), TypeProject.ANDROID_APP, 10)
    private val nodes = listOf(leaf, mid, top, app)
    private val names = ProjectNameMaps(
        mapOf(0 to "core", 1 to "model", 2 to "feature", 3 to "application"),
        mapOf(leaf.id to "base", mid.id to "data", top.id to "screen", app.id to "app")
    )

    fun write(root: File, profile: Versions = versions) {
        ProjectWriter(
            nodes, ProjectLayout.languageAttributes(root.path, Language.XDL), profile, TypeProjectRequested.ANDROID,
            TypeOfStringResources.NORMAL, true, GradleWrapper(Language.XDL.defaultGradle()), false, "sample", names
        ).write(XdlAndroidRenderer(names))
    }
}

class XdlAndroidRendererTest {
    @Test
    fun `Room KSP2 candidate wires compiler runtime schemas and tests`(@TempDir root: File) {
        val versions = AndroidXdlFixture.versions.copy(android = AndroidXdlFixture.versions.android.copy(roomDatabase = true))
        AndroidXdlFixture.write(root, versions)
        val settings = root.resolve("settings.gradle.xdl").readText()
        assertTrue(settings.contains("room true"))
        assertTrue(settings.contains("androidx.room:room-runtime:2.8.5"))
        assertTrue(settings.contains("androidx.room:room-testing:2.8.5"))
        val buildLogic = root.resolve("build-logic/build.gradle.xdl").readText()
        assertTrue(buildLogic.contains("androidx.room:room-gradle-plugin:2.8.5"))
        assertTrue(buildLogic.contains("com.google.devtools.ksp:symbol-processing-gradle-plugin:2.3.4"))
        val reaction = root.resolve("build-logic/src/main/kotlin/com/logic/xdl/AndroidReactions.kt").readText()
        assertTrue(reaction.contains("apply(\"androidx.room\")"))
        assertTrue(reaction.contains("schemaDirectory"))
        assertTrue(reaction.contains("add(\"ksp\", \"androidx.room:room-compiler:2.8.5\")"))
    }

    @Test
    fun `KMP libraries use androidMain and host tests with an Android app consumer`(@TempDir root: File) {
        val versions = AndroidXdlFixture.versions
        AndroidXdlFixture.write(root, versions.copy(android = versions.android.copy(kotlinMultiplatformLibrary = true)))
        val library = root.resolve("feature/screen")
        assertTrue(library.resolve("build.gradle.xdl").readText().startsWith("androidKmpLibrary {"))
        assertTrue(library.resolve("src/androidMain/kotlin").walk().any { it.extension == "kt" })
        assertTrue(library.resolve("src/androidMain/res/values/strings.xml").isFile)
        assertTrue(library.resolve("src/androidHostTest/kotlin").walk().any { it.extension == "kt" })
        assertFalse(library.resolve("src/main").exists())
        assertTrue(root.resolve("application/app/build.gradle.xdl").readText().startsWith("androidApplication {"))
        assertTrue(root.resolve("application/app/src/main/AndroidManifest.xml").isFile)
    }

    @Test
    fun `Metro wires compiler and runtime into Android apps and libraries without Hilt`(@TempDir root: File) {
        AndroidXdlFixture.write(root, AndroidXdlFixture.metroVersions)
        val settings = root.resolve("settings.gradle.xdl").readText()
        assertTrue(settings.contains("metro true"))
        assertTrue(settings.contains("dev.zacsweers.metro:runtime:1.6.1"))
        val build = root.resolve("build-logic/build.gradle.xdl").readText()
        assertTrue(build.contains("dev.zacsweers.metro:gradle-plugin:1.6.1"))
        val reaction = root.resolve("build-logic/src/main/kotlin/com/logic/xdl/AndroidReactions.kt").readText()
        assertTrue(reaction.contains("pluginManager.apply(\"dev.zacsweers.metro\")"))
        val application = root.resolve("application/app/src/main").walk()
            .single { it.name == "MainApplication.kt" }.readText()
        assertTrue(application.contains("createGraph()"))
        assertTrue(application.contains("@DependencyGraph"))
        for (module in listOf("application/app", "feature/screen")) {
            val sources = root.resolve("$module/src/main").walk().filter { it.extension == "kt" }.map { it.readText() }.toList()
            assertTrue(sources.any { it.contains("dev.zacsweers.metro.Inject") })
            assertFalse(sources.any { it.contains("dagger.hilt") || it.contains("javax.inject") })
        }
        assertFalse(settings.contains("hilt", ignoreCase = true))
    }

    @Test
    fun `Hilt candidate wires processors and plugins for app and libraries`(
        @TempDir root: File,
    ) {
        AndroidXdlFixture.write(root, AndroidXdlFixture.hiltVersions)
        val build = root.resolve("build-logic/build.gradle.xdl").readText()
        assertTrue(build.contains("com.google.dagger:hilt-android-gradle-plugin:2.60.1"))
        assertTrue(build.contains("com.google.devtools.ksp:symbol-processing-gradle-plugin:2.3.4"))
        val reaction = root.resolve("build-logic/src/main/kotlin/com/logic/xdl/AndroidReactions.kt").readText()
        assertTrue(reaction.contains("apply(\"com.google.devtools.ksp\")"))
        assertTrue(reaction.contains("apply(\"com.google.dagger.hilt.android\")"))
        assertTrue(reaction.contains("enableAggregatingTask = false"))
        assertTrue(reaction.contains("add(\"ksp\", \"com.google.dagger:hilt-compiler:2.60.1\")"))
        assertTrue(reaction.contains("add(\"ksp\", \"androidx.hilt:hilt-compiler:1.4.0\")"))
        assertTrue(
            root
                .resolve("application/app/src/main")
                .walk()
                .filter { it.extension == "kt" }
                .any { it.readText().contains("@HiltAndroidApp") },
        )
        assertTrue(
            root
                .resolve("feature/screen/src/main")
                .walk()
                .filter { it.extension == "kt" }
                .any { it.readText().contains("@Inject") },
        )
    }

    @Test
    fun `Hilt candidate rejects other processors and version combinations before writing`(
        @TempDir root: File,
    ) {
        val versions = AndroidXdlFixture.hiltVersions
        val candidates =
            listOf(
                versions.copy(kotlin = versions.kotlin.copy(kotlinProcessor = KotlinProcessor(Processor.KAPT))),
                versions.copy(kotlin = versions.kotlin.copy(kotlinProcessor = KotlinProcessor(Processor.KSP))),
                versions.copy(kotlin = versions.kotlin.copy(ksp = "2.3.3")),
                versions.copy(android = versions.android.copy(hilt = "2.56.2")),
                versions.copy(android = versions.android.copy(hiltAandroidx = "1.2.0")),
            )
        candidates.forEach {
            assertThrows<GenerationValidationException> { AndroidXdlFixture.write(root, it) }
            assertTrue(root.listFiles().orEmpty().isEmpty())
        }
    }

    @Test
    fun `app and library reuse Android sources and preserve project scopes`(@TempDir root: File) {
        AndroidXdlFixture.write(root)
        val app = root.resolve("application/app/build.gradle.xdl").readText()
        assertTrue(app.contains("""applicationId "com.awesomeapp.app""""))
        assertFalse(app.contains("testProjects"))
        val lib = root.resolve("feature/screen/build.gradle.xdl").readText()
        assertTrue(lib.contains("""projects [":model:data"]"""))
        assertTrue(lib.contains("""testProjects [":model:data", ":core:base"]"""))
        assertTrue(root.resolve("application/app/src/main/AndroidManifest.xml").isFile)
        assertTrue(root.resolve("feature/screen/src/test").walk().any { it.extension == "kt" })
        val settings = root.resolve("settings.gradle.xdl").readText()
        assertTrue(settings.contains("androidx.compose:compose-bom:${AndroidXdlFixture.versions.android.composeBom}"))
        assertTrue(settings.substringBefore("plugins [").contains("https://dl.google.com/dl/android/maven2/"))
        assertTrue(settings.contains("minorApi 1"))
        assertTrue(root.resolve("build-logic/build.gradle.xdl").readText().contains("com.android.tools.build:gradle:9.5.3"))
        assertFalse(root.resolve("build-logic/build.gradle.xdl").readText().contains("hilt"))
        val reaction = root.resolve("build-logic/src/main/kotlin/com/logic/xdl/AndroidReactions.kt").readText()
        assertFalse(reaction.contains("com.google.devtools.ksp"))
        assertFalse(reaction.contains("com.google.dagger.hilt.android"))
        assertFalse(root.resolve("build.gradle.kts").exists())
    }

    @Test
    fun `unsupported profiles fail before writing`(@TempDir root: File) {
        val versions = AndroidXdlFixture.versions
        listOf(
            versions.copy(
                android = versions.android.copy(roomDatabase = true),
                kotlin = versions.kotlin.copy(kotlinProcessor = KotlinProcessor(Processor.KSP)),
            ),
            versions.copy(
                android = versions.android.copy(roomDatabase = true),
                kotlin = versions.kotlin.copy(kotlinProcessor = KotlinProcessor(Processor.KAPT)),
            ),
            versions.copy(android = versions.android.copy(roomDatabase = true, room = "2.8.4")),
            versions.copy(android = versions.android.copy(kotlinMultiplatformLibrary = true), project = Project(jdk = "23")),
            versions.copy(android = versions.android.copy(agp = "8.13.0"))
        ).forEach {
            assertThrows<GenerationValidationException> { AndroidXdlFixture.write(root, it) }
        }
        assertTrue(root.listFiles().orEmpty().isEmpty())
    }
}
