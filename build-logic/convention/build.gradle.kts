plugins {
    `kotlin-dsl`
    kotlin("jvm") version "2.5.0"
}

dependencies {
    implementation("org.jetbrains.kotlin:kotlin-gradle-plugin:2.5.0")
}


gradlePlugin {
    plugins {
        register("kotlinPlugin") {
            id = "awesome.kotlin.plugin"
            implementationClass = "com.logic.PluginJvmLib"
        }
    }
}
