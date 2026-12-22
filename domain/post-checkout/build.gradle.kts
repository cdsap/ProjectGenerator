plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":feature:forecast-login"))
    implementation(project(":feature:audio-contact"))
    implementation(project(":feature:podcast-contact"))
    implementation(project(":feature:article-contact"))
    implementation(project(":feature:network-identity"))
    implementation(project(":feature:media-contact"))
    implementation(project(":feature:alarm-login"))
}
