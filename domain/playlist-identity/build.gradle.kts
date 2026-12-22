plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":feature:photo-login"))
    implementation(project(":feature:message-identity"))
    implementation(project(":feature:checkout-identity"))
    implementation(project(":feature:article-login"))
    implementation(project(":feature:user-login"))
    implementation(project(":feature:audio-contact"))
    implementation(project(":feature:session-login"))
    implementation(project(":feature:status-login"))
    implementation(project(":feature:task-login"))
    implementation(project(":feature:map-contact"))
    implementation(project(":feature:search-login"))
    implementation(project(":feature:account-login"))
    implementation(project(":feature:sync-identity"))
    implementation(project(":feature:gallery-contact"))
    implementation(project(":feature:weather-contact"))
}
