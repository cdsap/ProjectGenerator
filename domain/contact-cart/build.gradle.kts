plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":feature:message-identity"))
    implementation(project(":feature:comment-login"))
    implementation(project(":feature:network-login"))
    implementation(project(":feature:location-identity"))
    implementation(project(":feature:cart-identity"))
    implementation(project(":feature:log-login"))
    implementation(project(":feature:note-login"))
    implementation(project(":feature:message-login"))
    implementation(project(":feature:setting-identity"))
    implementation(project(":feature:podcast-login"))
    implementation(project(":feature:checkout-identity"))
    implementation(project(":feature:contact-login"))
    implementation(project(":feature:search-identity"))
    implementation(project(":feature:checkout-login"))
    implementation(project(":feature:network-identity"))
}
