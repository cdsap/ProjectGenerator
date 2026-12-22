plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":feature:news-login"))
    implementation(project(":feature:push-login"))
    implementation(project(":feature:session-login"))
    implementation(project(":feature:location-login"))
    implementation(project(":feature:document-login"))
    implementation(project(":feature:gallery-contact"))
    implementation(project(":feature:comment-identity"))
    implementation(project(":feature:contact-identity"))
    implementation(project(":feature:photo-login"))
    implementation(project(":feature:feed-identity"))
    implementation(project(":feature:post-identity"))
    implementation(project(":feature:video-contact"))
    implementation(project(":feature:profile-identity"))
    implementation(project(":feature:network-login"))
    implementation(project(":feature:notification-identity"))
}
