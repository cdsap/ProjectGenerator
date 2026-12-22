plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":core:comment"))
    implementation(project(":core:audio"))
    implementation(project(":core:location-contact"))
    implementation(project(":core:search"))
    implementation(project(":core:task"))
    implementation(project(":core:feed"))
    implementation(project(":core:note-contact"))
    implementation(project(":core:status"))
    implementation(project(":core:forecast"))
    implementation(project(":core:account"))
    implementation(project(":core:file-contact"))
    implementation(project(":core:log"))
    implementation(project(":core:push"))
    implementation(project(":core:alarm-contact"))
    implementation(project(":core:network"))
    implementation(project(":core:profile-contact"))
}
