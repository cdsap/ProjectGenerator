package io.github.cdsap.projectgenerator.generator.xdl

import io.github.cdsap.projectgenerator.ProjectNameMaps
import io.github.cdsap.projectgenerator.model.DependencyInjection
import io.github.cdsap.projectgenerator.model.GenerationValidationException
import io.github.cdsap.projectgenerator.model.LanguageAttributes
import io.github.cdsap.projectgenerator.model.Processor
import io.github.cdsap.projectgenerator.model.ProjectGraph
import io.github.cdsap.projectgenerator.model.TypeProject
import io.github.cdsap.projectgenerator.model.Versions
import io.github.cdsap.projectgenerator.model.validateAndroidXdlHilt
import io.github.cdsap.projectgenerator.model.validateAndroidXdlMetro
import io.github.cdsap.projectgenerator.model.validateAndroidXdlRoom
import java.io.File

internal class XdlAndroidRenderer(
    nameMaps: ProjectNameMaps,
    private val develocity: Boolean = false
) : XdlRenderer(nameMaps) {
    private var kmpLibraries = false

    override fun validate(nodes: List<ProjectGraph>, projectName: String, projectRootPath: String, versions: Versions) {
        super.validate(nodes, projectName, projectRootPath, versions)
        if (versions.android.kotlinMultiplatformLibrary && versions.di != DependencyInjection.NONE) {
            throw GenerationValidationException("Android XDL KMP libraries require --di none.")
        }
        if (versions.di == DependencyInjection.HILT) validateAndroidXdlHilt(versions, false)
        if (versions.di == DependencyInjection.METRO) validateAndroidXdlMetro(versions)
        if (versions.android.roomDatabase) validateAndroidXdlRoom(versions, false)
        if (versions.di !in setOf(DependencyInjection.NONE, DependencyInjection.HILT, DependencyInjection.METRO) ||
            versions.kotlin.kotlinProcessor.processor != Processor.KSP2
        ) {
            throw GenerationValidationException("Android XDL candidates require --di none, hilt or metro and KSP2 processor settings.")
        }
        if (versions.android.agp != "9.5.3" || versions.kotlin.kgp != "2.5.0" || versions.project.jdk !in setOf("21", "23")) {
            throw GenerationValidationException("Android XDL requires AGP 9.5.3, Kotlin 2.5.0 and JDK 21 or 23.")
        }
        if (versions.additionalBuildGradleRootPlugins.isNotEmpty() || versions.additionalSettingsPlugins.isNotEmpty()) {
            throw GenerationValidationException("Disable additional plugins for the Android XDL baseline.")
        }
        if (!develocity && File(projectRootPath, "build-logic/src/main/xdl/scan.xdls").exists()) {
            throw GenerationValidationException("Existing Develocity configuration conflicts with XDL. Choose a new --output-dir.")
        }
        if (versions.android.kotlinMultiplatformLibrary && versions.project.jdk != "21") {
            throw GenerationValidationException("Android XDL KMP libraries require the verified JDK 21 toolchain. Set project.jdk: '21'.")
        }
        kmpLibraries = versions.android.kotlinMultiplatformLibrary
        nodes.forEach {
            if (it.type != TypeProject.ANDROID_APP && it.type != TypeProject.ANDROID_LIB) {
                throw GenerationValidationException("Expected Android module: ${it.id}")
            }
            if (!namespace(it).substringAfterLast('.').matches(Regex("[a-zA-Z_][a-zA-Z_0-9]*"))) {
                throw GenerationValidationException("Invalid Android namespace: ${namespace(it)}")
            }
        }
    }

    override fun writeRoot(root: File, nodes: List<ProjectGraph>, versions: Versions, projectName: String) {
        val settings = buildString {
            appendLine("settings {")
            appendLine("  pluginManagement {")
            appendLine("""    includedBuilds ["build-logic"]""")
            appendLine("""    repositories [:mavenCentral, "https://dl.google.com/dl/android/maven2/", :gradlePluginPortal]""")
            appendLine("  }")
            appendLine("""  plugins [{ id "io.github.cdsap.generated.android.xdl" }]""")
            appendLine("""  dependencyResolutionManagement { repositories [:mavenCentral, "https://dl.google.com/dl/android/maven2/"] }""")
            appendLine("  rootProject { name ${literal(projectName)} }")
            if (develocity) {
                val url = versions.project.develocityUrl
                val server = if (url.isBlank()) "" else " server ${literal(url)} "
                appendLine("  buildScans {$server}")
            }
            appendLine("  include [")
            nodes.forEach { appendLine("    ${literal(path(it))},") }
            appendLine("  ]")
            appendLine("  defaults [AndroidDefaults {")
            appendLine("    metro ${versions.di == DependencyInjection.METRO}")
            appendLine("    room ${versions.android.roomDatabase}")
            appendLine("    javaVersion ${versions.project.jdk.toInt()}")
            appendLine("    compileSdk 37")
            appendLine("    minorApi 1")
            appendLine("    minSdk 24")
            appendLine("    targetSdk 36")
            appendLine("    composeBom ${literal("androidx.compose:compose-bom:${versions.android.composeBom}")}")
            dependencies(versions).forEach { (configuration, libraries) ->
                appendLine("    $configuration [")
                libraries.forEach { appendLine("      ${literal(it)},") }
                appendLine("    ]")
            }
            appendLine("  }]")
            appendLine("}")
        }
        root.resolve("settings.gradle.xdl").writeText(settings)
        val templates = listOf(
            "settings.gradle.xdl",
            "build.gradle.xdl",
            "src/main/xdl/io.github.cdsap.generated.android.xdl.xdl",
            "src/main/xdl/android.xdls",
            "src/main/kotlin/com/logic/xdl/AndroidReactions.kt"
        )
        val metroPlugin = if (versions.di == DependencyInjection.METRO) {
            "\"dev.zacsweers.metro:gradle-plugin:${versions.android.metroPlugin}\","
        } else {
            ""
        }
        templates.forEach { path ->
            val resource = "/xdl/android/build-logic/$path"
            val template = checkNotNull(javaClass.getResourceAsStream(resource)) { "Missing template: $resource" }
                .bufferedReader().use { it.readText() }
            val file = root.resolve("build-logic/$path")
            file.parentFile.mkdirs()
            file.writeText(
                template.replace("@kgp@", versions.kotlin.kgp).replace("@agp@", versions.android.agp)
                    .replace("@metroPlugin@", metroPlugin)
                    .replace("@processorDependencies@", processorDependencies(versions))
                    .replace("@hiltConfiguration@", hiltConfiguration(versions))
                    .replace("@roomConfiguration@", roomConfiguration(versions))
                    .replace("@scanDependencies@", scanDependencies(versions))
                    .replace("@scanReaction@", if (develocity) ", :com.logic.xdl.ScanReaction" else "")
            )
        }
        if (develocity) {
            listOf("src/main/xdl/scan.xdls", "src/main/kotlin/com/logic/xdl/ScanReaction.kt").forEach { path ->
                val resource = "/xdl/jvm/build-logic/$path"
                val template = checkNotNull(javaClass.getResourceAsStream(resource)) { "Missing template: $resource" }
                    .bufferedReader().use { it.readText() }
                val file = root.resolve("build-logic/$path")
                file.parentFile.mkdirs()
                file.writeText(template)
            }
        }
    }

    private fun scanDependencies(versions: Versions): String =
        if (develocity) {
            """
            "com.gradle:develocity-gradle-plugin:${versions.project.develocity}",
            "com.gradle:common-custom-user-data-gradle-plugin:${versions.project.ccud}",
            """.trimIndent()
        } else {
            ""
        }

    private fun processorDependencies(versions: Versions): String = buildString {
        if (versions.di == DependencyInjection.HILT || versions.android.roomDatabase) {
            appendLine("\"com.google.devtools.ksp:symbol-processing-gradle-plugin:${versions.kotlin.ksp}\",")
        }
        if (versions.di == DependencyInjection.HILT) {
            appendLine("\"com.google.dagger:hilt-android-gradle-plugin:${versions.android.hilt}\",")
        }
        if (versions.android.roomDatabase) {
            appendLine("\"androidx.room:room-gradle-plugin:${versions.android.room}\",")
        }
    }.trimEnd()

    private fun hiltConfiguration(versions: Versions): String =
        if (versions.di == DependencyInjection.HILT) {
            """
            project.pluginManager.apply("com.google.devtools.ksp")
            project.pluginManager.apply("com.google.dagger.hilt.android")
            // Hilt's separate aggregation task cannot read Kotlin 2.5 metadata; aggregate through KSP instead.
            project.extensions.getByType(dagger.hilt.android.plugin.HiltExtension::class.java).enableAggregatingTask = false
            with(project.dependencies) {
                add("implementation", "com.google.dagger:hilt-android:${versions.android.hilt}")
                add("implementation", "androidx.hilt:hilt-work:${versions.android.hiltAandroidx}")
                add("ksp", "com.google.dagger:hilt-compiler:${versions.android.hilt}")
                add("ksp", "androidx.hilt:hilt-compiler:${versions.android.hiltAandroidx}")
            }
            """.trimIndent().prependIndent("    ")
        } else {
            ""
        }

    private fun roomConfiguration(versions: Versions): String =
        if (versions.android.roomDatabase) {
            """
            project.pluginManager.apply("com.google.devtools.ksp")
            project.pluginManager.apply("androidx.room")
            project.extensions.getByType(androidx.room.gradle.RoomExtension::class.java)
                .schemaDirectory(project.layout.projectDirectory.dir("schemas").asFile.path)
            with(project.dependencies) {
                add("ksp", "androidx.room:room-compiler:${versions.android.room}")
            }
            """.trimIndent().prependIndent("    ")
        } else {
            ""
        }

    private fun namespace(node: ProjectGraph) = "com.awesomeapp." + path(node).substringAfterLast(':').replace("-", "")

    override fun generateBuildFiles(node: ProjectGraph, lang: LanguageAttributes, generateUnitTests: Boolean) {
        val app = node.type == TypeProject.ANDROID_APP
        val direct = node.nodes.filter { it.layer != node.layer }.map(::path).distinct()
        val content = buildString {
            appendLine(if (app) "androidApplication {" else if (kmpLibraries) "androidKmpLibrary {" else "androidLibrary {")
            appendLine("  namespace ${literal(namespace(node))}")
            if (app) appendLine("  applicationId ${literal(namespace(node))}")
            if (direct.isNotEmpty()) appendLine("  projects [${direct.joinToString(transform = ::literal)}]")
            if (!app && generateUnitTests) {
                val tests = direct.toMutableSet()
                val visited = mutableSetOf<String>()
                fun collect(current: ProjectGraph) {
                    if (!visited.add(current.id)) return
                    current.nodes.filter { it.layer != node.layer }.forEach {
                        tests.add(path(it))
                        collect(it)
                    }
                }
                node.nodes.forEach(::collect)
                if (tests.isNotEmpty()) appendLine("  testProjects [${tests.joinToString(transform = ::literal)}]")
            }
            appendLine("}")
        }
        val module = File(lang.projectName, path(node).drop(1).replace(':', '/'))
        module.mkdirs()
        module.resolve("build.gradle.xdl").writeText(content)
    }

    private fun dependencies(versions: Versions): Map<String, List<String>> = with(versions) {
        val metroRuntime = if (di == DependencyInjection.METRO) listOf("dev.zacsweers.metro:runtime:${android.metro}") else emptyList()
        val roomRuntime = if (android.roomDatabase) {
            listOf("androidx.room:room-runtime:${android.room}", "androidx.room:room-ktx:${android.room}")
        } else {
            emptyList()
        }
        val roomTesting = if (android.roomDatabase) listOf("androidx.room:room-testing:${android.room}") else emptyList()
        mapOf(
            "implementation" to metroRuntime + roomRuntime + listOf(
                "androidx.core:core-ktx:${android.androidxCore}",
                "androidx.appcompat:appcompat:${android.appcompat}",
                "com.google.android.material:material:${android.material}",
                "androidx.lifecycle:lifecycle-viewmodel-ktx:${android.lifecycle}",
                "androidx.lifecycle:lifecycle-runtime-ktx:${android.lifecycle}",
                "androidx.lifecycle:lifecycle-livedata-ktx:${android.lifecycle}",
                "androidx.lifecycle:lifecycle-common-java8:${android.lifecycle}",
                "org.jetbrains.kotlinx:kotlinx-coroutines-android:${kotlin.coroutines}",
                "androidx.fragment:fragment-ktx:${android.fragment}",
                "androidx.activity:activity-ktx:${android.activity}",
                "androidx.constraintlayout:constraintlayout:${android.constraintlayout}",
                "androidx.work:work-runtime-ktx:${android.work}",
                "androidx.compose.ui:ui",
                "androidx.compose.ui:ui-graphics",
                "androidx.compose.ui:ui-tooling-preview",
                "androidx.compose.material3:material3",
                "androidx.compose.runtime:runtime",
                "androidx.compose.runtime:runtime-livedata",
                "androidx.activity:activity-compose:${android.activity}",
                "androidx.lifecycle:lifecycle-viewmodel-compose:${android.lifecycle}"
            ),
            "debugImplementation" to listOf("androidx.compose.ui:ui-tooling", "androidx.compose.ui:ui-test-manifest"),
            "testImplementation" to roomTesting + listOf(
                "junit:junit:${testing.junit4}",
                "org.junit.vintage:junit-vintage-engine:${testing.junit5}",
                "org.jetbrains.kotlinx:kotlinx-coroutines-test:${kotlin.coroutines}",
                "androidx.arch.core:core-testing:${testing.coreTesting}",
                "io.mockk:mockk:${testing.mockk}",
                "com.google.truth:truth:${testing.truth}",
                "org.jetbrains.kotlin:kotlin-test:${kotlin.kotlinTest}",
                "androidx.test:core:1.5.0",
                "androidx.work:work-testing:${android.work}",
                "org.robolectric:robolectric:${android.robolectric}",
                "androidx.test.ext:junit:${testing.junitExt}"
            ),
            "androidTestImplementation" to listOf("androidx.test.espresso:espresso-core:${android.espresso}")
        )
    }
}
