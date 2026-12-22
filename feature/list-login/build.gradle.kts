plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":core:group"))
    implementation(project(":core:status"))
    implementation(project(":core:log"))
    implementation(project(":core:search-contact"))
    implementation(project(":core:event"))
    implementation(project(":core:media"))
    implementation(project(":core:task-contact"))
    implementation(project(":core:calendar-contact"))
    implementation(project(":core:timer"))
}
