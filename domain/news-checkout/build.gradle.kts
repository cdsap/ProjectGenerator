plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":feature:message-login"))
    implementation(project(":feature:photo-contact"))
    implementation(project(":feature:contact-login"))
    implementation(project(":feature:alarm-login"))
    implementation(project(":feature:sync-login"))
    implementation(project(":feature:search-login"))
    implementation(project(":feature:identity-login"))
    implementation(project(":feature:session-login"))
    implementation(project(":feature:account-login"))
}
