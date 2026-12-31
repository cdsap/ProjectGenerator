package local.kotlin

import org.gradle.api.Project
import org.gradle.api.plugins.JavaPluginExtension
import org.gradle.api.tasks.testing.Test
import org.gradle.api.xdl.Reaction
import org.gradle.api.xdl.ReactionScope
import org.gradle.jvm.toolchain.JavaToolchainService
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension

class KotlinLibraryReaction : Reaction<KotlinLibrary, Project> {
    override fun on(
        data: KotlinLibrary,
        context: Project,
        scope: ReactionScope,
    ) {
        context.pluginManager.apply("org.jetbrains.kotlin.jvm")
        context.pluginManager.apply("java-library")
        context.extensions.getByType(KotlinJvmProjectExtension::class.java).jvmToolchain(data.javaVersion().get())
        data.dependencies().orNull.orEmpty().forEach { dependency ->
            context.dependencies.add("implementation", context.dependencies.project(mapOf("path" to dependency.project().get())))
        }
        context.dependencies.add("testImplementation", "org.junit.jupiter:junit-jupiter:5.11.4")
        context.dependencies.add("testRuntimeOnly", "org.junit.platform:junit-platform-launcher:1.11.4")
        context.tasks.withType(Test::class.java).configureEach { it.useJUnitPlatform() }
        context.tasks.register("spikeEnvironment") {
            it.doLast {
                val toolchain = context.extensions.getByType(JavaPluginExtension::class.java).toolchain
                val launcher =
                    context.extensions
                        .getByType(JavaToolchainService::class.java)
                        .launcherFor(toolchain)
                        .get()
                println("SPIKE project=${context.path} KGP=2.4.21 target=${toolchain.languageVersion.get()}")
                println("SPIKE daemon=${System.getProperty("java.runtime.version")} vendor=${System.getProperty("java.vendor")}")
                println("SPIKE toolchain=${launcher.metadata.javaRuntimeVersion} vendor=${launcher.metadata.vendor}")
            }
        }
    }
}
