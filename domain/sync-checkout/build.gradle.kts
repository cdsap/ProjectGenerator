plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":feature:post-identity"))
    implementation(project(":feature:identity-login"))
    implementation(project(":feature:weather-contact"))
    implementation(project(":feature:search-identity"))
    implementation(project(":feature:cart-login"))
}
