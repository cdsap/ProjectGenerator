plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":core:photo"))
    implementation(project(":core:timer-contact"))
    implementation(project(":core:location-contact"))
    implementation(project(":core:document"))
    implementation(project(":core:login"))
    implementation(project(":core:news"))
    implementation(project(":core:analytics"))
}
