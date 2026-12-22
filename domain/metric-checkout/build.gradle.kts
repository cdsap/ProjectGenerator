plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":feature:status-login"))
    implementation(project(":feature:weather-contact"))
    implementation(project(":feature:contact-login"))
    implementation(project(":feature:message-login"))
    implementation(project(":feature:sync-login"))
    implementation(project(":feature:push-login"))
    implementation(project(":feature:setting-identity"))
    implementation(project(":feature:network-login"))
}
