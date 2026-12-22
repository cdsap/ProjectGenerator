plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":core:network-contact"))
    implementation(project(":core:cart"))
    implementation(project(":core:message-contact"))
    implementation(project(":core:push-contact"))
    implementation(project(":core:status"))
    implementation(project(":core:file-contact"))
    implementation(project(":core:timer"))
}
