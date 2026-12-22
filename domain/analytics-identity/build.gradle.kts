plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":feature:account-login"))
    implementation(project(":feature:photo-contact"))
    implementation(project(":feature:identity-login"))
    implementation(project(":feature:log-login"))
    implementation(project(":feature:feed-login"))
    implementation(project(":feature:cart-login"))
    implementation(project(":feature:setting-identity"))
    implementation(project(":feature:article-contact"))
    implementation(project(":feature:session-login"))
    implementation(project(":feature:user-identity"))
    implementation(project(":feature:audio-login"))
    implementation(project(":feature:video-login"))
}
