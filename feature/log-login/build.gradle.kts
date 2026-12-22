plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":core:analytics"))
    implementation(project(":core:feed"))
    implementation(project(":core:file-contact"))
    implementation(project(":core:session-contact"))
    implementation(project(":core:message-contact"))
    implementation(project(":core:photo"))
    implementation(project(":core:status-contact"))
    implementation(project(":core:checkout-contact"))
    implementation(project(":core:notification"))
    implementation(project(":core:search-contact"))
    implementation(project(":core:account-contact"))
    implementation(project(":core:notification-contact"))
}
