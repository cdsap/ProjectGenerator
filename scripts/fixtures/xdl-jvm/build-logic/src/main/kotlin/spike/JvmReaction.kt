package spike

import org.gradle.api.Project
import org.gradle.api.xdl.Reaction
import org.gradle.api.xdl.ReactionScope
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension

class JvmReaction : Reaction<JvmModule, Project> {
    override fun on(data: JvmModule, context: Project, scope: ReactionScope) {
        context.pluginManager.apply("org.jetbrains.kotlin.jvm")
        context.extensions.getByType(KotlinJvmProjectExtension::class.java).jvmToolchain(data.javaVersion().get())
        val dependencies = context.dependencies
        data.projects().getOrElse(emptyList()).forEach { dependency ->
            dependencies.add("implementation", dependencies.project(mapOf("path" to dependency.project().get())))
        }
        data.testImplementation().getOrElse(emptyList()).forEach { coordinate ->
            dependencies.add("testImplementation", coordinate)
        }
    }
}
