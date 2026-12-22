plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":feature:weather-contact"))
    implementation(project(":feature:search-identity"))
    implementation(project(":feature:contact-identity"))
    implementation(project(":feature:setting-login"))
    implementation(project(":feature:search-login"))
    implementation(project(":feature:map-login"))
    implementation(project(":feature:podcast-contact"))
    implementation(project(":feature:podcast-login"))
    implementation(project(":feature:document-login"))
    implementation(project(":feature:analytics-login"))
    implementation(project(":feature:forecast-login"))
    implementation(project(":feature:forecast-contact"))
    implementation(project(":feature:playlist-login"))
    implementation(project(":feature:list-login"))
    implementation(project(":feature:comment-login"))
    implementation(project(":feature:checkout-identity"))
    implementation(project(":feature:media-contact"))
}
