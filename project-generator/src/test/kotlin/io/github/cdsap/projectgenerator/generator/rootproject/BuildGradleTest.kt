package io.github.cdsap.projectgenerator.generator.rootproject

import io.github.cdsap.projectgenerator.model.Android
import io.github.cdsap.projectgenerator.model.Kotlin
import io.github.cdsap.projectgenerator.model.KotlinProcessor
import io.github.cdsap.projectgenerator.model.Processor
import io.github.cdsap.projectgenerator.model.Versions
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class BuildGradleTest {
    @Test
    fun `jvm root declares the configured kotlin plugin using syntax shared by groovy and kotlin DSL`() {
        val versions = Versions(kotlin = Kotlin(kgp = "2.4.0"))
        val result = BuildGradle().getJvm(versions)

        assertTrue(result.contains("""id("org.jetbrains.kotlin.jvm") version "2.4.0" apply false"""))
    }

    @Test
    fun `android root build file omits kotlin android plugin for agp9 built in kotlin`() {
        val result = BuildGradle().getAndroid(Versions(), Versions().di)

        assertFalse(result.contains("libs.plugins.kotlin.android"))
    }

    @Test
    fun `android root build file keeps kotlin android plugin before agp9`() {
        val result = BuildGradle().getAndroid(Versions(android = Android(agp = "8.13.0")), Versions().di)

        assertTrue(result.contains("alias(libs.plugins.kotlin.android) apply false"))
    }

    @Test
    fun `android root build file omits ksp plugin for kapt`() {
        val versions = Versions(kotlin = Kotlin(kotlinProcessor = KotlinProcessor(Processor.KAPT)))

        val result = BuildGradle().getAndroid(versions, versions.di)

        assertFalse(result.contains("libs.plugins.kotlin.ksp"))
    }

    @Test
    fun `android root declares the convention plugins without applying them`() {
        val result = BuildGradle().getAndroid(Versions(), Versions().di)

        assertTrue(result.contains("""id("awesome.androidapp.plugin") apply false"""))
        assertTrue(result.contains("""id("awesome.androidlib.plugin") apply false"""))
        assertFalse(result.contains("awesome.android.kmp.lib.plugin"))
    }

    @Test
    fun `android root declares the kmp convention plugin for kotlin multiplatform libraries`() {
        val versions = Versions(android = Android(kotlinMultiplatformLibrary = true))
        val result = BuildGradle().getAndroid(versions, versions.di)

        assertTrue(result.contains("""id("awesome.androidapp.plugin") apply false"""))
        assertTrue(result.contains("""id("awesome.android.kmp.lib.plugin") apply false"""))
        assertFalse(result.contains("awesome.androidlib.plugin"))
    }

    @Test
    fun `jvm root declares the convention plugin without applying it`() {
        val result = BuildGradle().getJvm(Versions())

        assertTrue(result.contains("""id("awesome.kotlin.plugin") apply false"""))
    }
}
