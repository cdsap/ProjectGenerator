plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":feature:contact-identity"))
    implementation(project(":feature:post-identity"))
    implementation(project(":feature:push-login"))
    implementation(project(":feature:file-login"))
    implementation(project(":feature:feed-identity"))
    implementation(project(":feature:podcast-login"))
    implementation(project(":feature:news-login"))
    implementation(project(":feature:weather-contact"))
    implementation(project(":feature:playlist-contact"))
    implementation(project(":feature:setting-login"))
    implementation(project(":feature:podcast-contact"))
    implementation(project(":feature:news-contact"))
    implementation(project(":feature:photo-contact"))
    implementation(project(":feature:audio-login"))
    implementation(project(":feature:profile-identity"))
}
