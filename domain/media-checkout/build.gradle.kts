plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":feature:message-identity"))
    implementation(project(":feature:post-login"))
    implementation(project(":feature:user-login"))
    implementation(project(":feature:podcast-contact"))
    implementation(project(":feature:identity-identity"))
    implementation(project(":feature:status-login"))
    implementation(project(":feature:video-contact"))
    implementation(project(":feature:profile-identity"))
    implementation(project(":feature:todo-login"))
    implementation(project(":feature:user-identity"))
    implementation(project(":feature:comment-login"))
    implementation(project(":feature:checkout-login"))
    implementation(project(":feature:report-login"))
    implementation(project(":feature:network-identity"))
}
