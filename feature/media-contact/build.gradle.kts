plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":core:contact-contact"))
    implementation(project(":core:message"))
    implementation(project(":core:news"))
    implementation(project(":core:login-contact"))
    implementation(project(":core:alarm"))
    implementation(project(":core:feed"))
    implementation(project(":core:task"))
    implementation(project(":core:search"))
    implementation(project(":core:notification-contact"))
    implementation(project(":core:analytics-contact"))
    implementation(project(":core:timer-contact"))
}
