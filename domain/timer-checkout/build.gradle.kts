plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":feature:location-login"))
    implementation(project(":feature:map-contact"))
    implementation(project(":feature:notification-identity"))
    implementation(project(":feature:weather-login"))
    implementation(project(":feature:setting-login"))
    implementation(project(":feature:feed-login"))
    implementation(project(":feature:sync-identity"))
    implementation(project(":feature:list-contact"))
    implementation(project(":feature:todo-login"))
    implementation(project(":feature:user-login"))
    implementation(project(":feature:contact-login"))
    implementation(project(":feature:article-contact"))
    implementation(project(":feature:news-contact"))
    implementation(project(":feature:post-identity"))
}
