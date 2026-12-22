plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":feature:comment-login"))
    implementation(project(":feature:setting-login"))
    implementation(project(":feature:session-login"))
    implementation(project(":feature:todo-contact"))
    implementation(project(":feature:podcast-contact"))
    implementation(project(":feature:video-login"))
    implementation(project(":feature:profile-identity"))
    implementation(project(":feature:note-login"))
    implementation(project(":feature:search-identity"))
    implementation(project(":feature:post-identity"))
    implementation(project(":feature:log-login"))
    implementation(project(":feature:feed-identity"))
    implementation(project(":feature:event-login"))
    implementation(project(":feature:notification-login"))
}
