plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":core:user-contact"))
    implementation(project(":core:alarm-contact"))
    implementation(project(":core:sync"))
    implementation(project(":core:notification-contact"))
    implementation(project(":core:log"))
    implementation(project(":core:event"))
    implementation(project(":core:photo"))
    implementation(project(":core:media"))
    implementation(project(":core:log-contact"))
    implementation(project(":core:post-contact"))
}
