plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":core:document-contact"))
    implementation(project(":core:analytics-contact"))
    implementation(project(":core:notification-contact"))
    implementation(project(":core:contact"))
}
