plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":feature:post-identity"))
    implementation(project(":feature:notification-identity"))
    implementation(project(":feature:todo-contact"))
    implementation(project(":feature:network-login"))
    implementation(project(":feature:media-contact"))
    implementation(project(":feature:comment-identity"))
    implementation(project(":feature:photo-login"))
    implementation(project(":feature:checkout-login"))
    implementation(project(":feature:search-identity"))
    implementation(project(":feature:document-login"))
    implementation(project(":feature:identity-login"))
    implementation(project(":feature:log-login"))
    implementation(project(":feature:search-login"))
    implementation(project(":feature:login-login"))
    implementation(project(":feature:sync-login"))
    implementation(project(":feature:note-login"))
}
