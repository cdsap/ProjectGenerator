plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":feature:podcast-login"))
    implementation(project(":feature:profile-identity"))
    implementation(project(":feature:cart-login"))
    implementation(project(":feature:metric-login"))
    implementation(project(":feature:notification-login"))
}
