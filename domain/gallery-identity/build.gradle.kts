plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":feature:contact-identity"))
    implementation(project(":feature:status-login"))
    implementation(project(":feature:file-login"))
    implementation(project(":feature:news-login"))
    implementation(project(":feature:push-login"))
    implementation(project(":feature:playlist-contact"))
    implementation(project(":feature:photo-contact"))
    implementation(project(":feature:search-login"))
    implementation(project(":feature:list-contact"))
}
