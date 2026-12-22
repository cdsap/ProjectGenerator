plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":feature:message-login"))
    implementation(project(":feature:podcast-login"))
    implementation(project(":feature:session-login"))
    implementation(project(":feature:photo-login"))
    implementation(project(":feature:file-login"))
    implementation(project(":feature:checkout-identity"))
    implementation(project(":feature:map-login"))
    implementation(project(":feature:setting-login"))
    implementation(project(":feature:document-login"))
    implementation(project(":feature:analytics-login"))
    implementation(project(":feature:checkout-login"))
}
