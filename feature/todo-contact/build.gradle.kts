plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":core:weather"))
    implementation(project(":core:article"))
    implementation(project(":core:list"))
    implementation(project(":core:contact-contact"))
    implementation(project(":core:location-contact"))
    implementation(project(":core:report-contact"))
    implementation(project(":core:document-contact"))
    implementation(project(":core:event"))
    implementation(project(":core:playlist"))
    implementation(project(":core:search"))
    implementation(project(":core:analytics"))
    implementation(project(":core:post"))
    implementation(project(":core:podcast"))
    implementation(project(":core:feed-contact"))
    implementation(project(":core:account"))
    implementation(project(":core:group"))
    implementation(project(":core:profile"))
    implementation(project(":core:log"))
    implementation(project(":core:notification-contact"))
    implementation(project(":core:metric"))
    implementation(project(":core:file-contact"))
    implementation(project(":core:setting-contact"))
}
