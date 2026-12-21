package com.logic.xdl

import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.CommonExtension
import com.android.build.api.dsl.KotlinMultiplatformAndroidLibraryTarget
import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.JavaVersion
import org.gradle.api.Project
import org.gradle.api.plugins.JavaPluginExtension
import org.gradle.api.xdl.Reaction
import org.gradle.api.xdl.ReactionScope
import org.gradle.jvm.toolchain.JavaLanguageVersion
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

class AppReaction : Reaction<AndroidApplication, Project> {
    override fun on(data: AndroidApplication, context: Project, scope: ReactionScope) {
        context.pluginManager.apply("com.android.application")
        val android = context.extensions.getByType(ApplicationExtension::class.java)
        configureAndroid(context, android, data)
        android.defaultConfig.apply {
            applicationId = data.applicationId().get()
            targetSdk = data.targetSdk().get()
            versionCode = 1
            versionName = "1.0"
        }
    }
}

class LibraryReaction : Reaction<AndroidLibrary, Project> {
    override fun on(data: AndroidLibrary, context: Project, scope: ReactionScope) {
        context.pluginManager.apply("com.android.library")
        configureAndroid(context, context.extensions.getByType(LibraryExtension::class.java), data)
    }
}

class KmpLibraryReaction : Reaction<AndroidKmpLibrary, Project> {
    override fun on(data: AndroidKmpLibrary, context: Project, scope: ReactionScope) {
        context.pluginManager.apply("com.android.kotlin.multiplatform.library")
        context.pluginManager.apply("org.jetbrains.kotlin.multiplatform")
        context.pluginManager.apply("org.jetbrains.kotlin.plugin.compose")
        val kotlin = context.extensions.getByType(KotlinMultiplatformExtension::class.java)
        kotlin.jvmToolchain(data.javaVersion().get())
        kotlin.targets.withType(KotlinMultiplatformAndroidLibraryTarget::class.java).configureEach { target ->
            target.apply {
                namespace = data.namespace().get()
                compileSdk {
                    version = release(data.compileSdk().get()) {
                        minorApiLevel = data.minorApi().get()
                    }
                }
                minSdk = data.minSdk().get()
                withHostTestBuilder {}
                withJava()
                androidResources.enable = true
            }
        }
        with(context.dependencies) {
            add("androidMainImplementation", platform(data.composeBom().get()))
            data.implementation().get().forEach { add("androidMainImplementation", it) }
            data.testImplementation().get().forEach { add("androidHostTestImplementation", it) }
            data.projects().getOrElse(emptyList()).forEach { add("androidMainImplementation", project(mapOf("path" to it))) }
            data.testProjects().getOrElse(emptyList()).forEach { add("androidHostTestImplementation", project(mapOf("path" to it))) }
        }
    }
}

private fun configureAndroid(project: Project, android: CommonExtension, data: AndroidDefaults) {
    if (data.metro().get()) {
        project.pluginManager.apply("dev.zacsweers.metro")
        android.testOptions.unitTests.isIncludeAndroidResources = true
    }
    project.pluginManager.apply("org.jetbrains.kotlin.plugin.compose")
    val jdk = data.javaVersion().get()
    project.extensions.getByType(JavaPluginExtension::class.java)
        .toolchain.languageVersion.set(JavaLanguageVersion.of(jdk))
    android.apply {
        namespace = data.namespace().get()
        compileSdk {
            version = release(data.compileSdk().get()) {
                minorApiLevel = data.minorApi().get()
            }
        }
        defaultConfig.apply {
            minSdk = data.minSdk().get()
            testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        }
        buildTypes.getByName("release").apply {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
        buildFeatures.compose = true
        compileOptions.apply {
            sourceCompatibility = JavaVersion.toVersion(jdk)
            targetCompatibility = JavaVersion.toVersion(jdk)
        }
        lint.apply {
            toolchain.apply {
                languageVersion.set(JavaLanguageVersion.of(jdk))
            }
        }
    }
    with(project.dependencies) {
        add("implementation", platform(data.composeBom().get()))
        data.implementation().get().forEach { add("implementation", it) }
        data.debugImplementation().get().forEach { add("debugImplementation", it) }
        data.testImplementation().get().forEach { add("testImplementation", it) }
        data.androidTestImplementation().get().forEach { add("androidTestImplementation", it) }
        data.projects().getOrElse(emptyList()).forEach { add("implementation", project(mapOf("path" to it))) }
        data.testProjects().getOrElse(emptyList()).forEach { add("testImplementation", project(mapOf("path" to it))) }
    }
@roomConfiguration@
@hiltConfiguration@
}
