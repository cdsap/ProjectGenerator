package com.logic.xdl

import org.gradle.api.Project
import org.gradle.api.plugins.JavaPluginExtension
import org.gradle.api.xdl.Reaction
import org.gradle.api.xdl.ReactionScope
import org.gradle.jvm.toolchain.JavaLanguageVersion
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension

class JvmReaction : Reaction<JvmModule, Project> {
    override fun on(data: JvmModule, context: Project, scope: ReactionScope) {
        context.pluginManager.apply("org.jetbrains.kotlin.jvm")
        val javaVersion = data.javaVersion().get()
        context.extensions.getByType(KotlinJvmProjectExtension::class.java).jvmToolchain(javaVersion)
        context.extensions.getByType(JavaPluginExtension::class.java)
            .toolchain.languageVersion.set(JavaLanguageVersion.of(javaVersion))

        val dependencies = context.dependencies
        dependencies.add("implementation", data.coroutines().get())
        dependencies.add("testImplementation", data.junit().get())
        dependencies.add("testImplementation", data.kotlinTest().get())
        dependencies.add("testImplementation", data.coroutinesTest().get())
        dependencies.add("testImplementation", data.vintageEngine().get())
        data.projects().getOrElse(emptyList()).forEach { dependency ->
            dependencies.add("implementation", dependencies.project(mapOf("path" to dependency.project().get())))
        }
    }
}
