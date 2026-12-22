plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":feature:contact-login"))
    implementation(project(":feature:account-login"))
    implementation(project(":feature:task-login"))
    implementation(project(":feature:playlist-login"))
    implementation(project(":feature:forecast-login"))
    implementation(project(":feature:notification-identity"))
    implementation(project(":feature:checkout-login"))
    implementation(project(":feature:profile-login"))
    implementation(project(":feature:user-login"))
    implementation(project(":feature:photo-login"))
    implementation(project(":feature:calendar-login"))
    implementation(project(":feature:identity-identity"))
    implementation(project(":feature:group-identity"))
    implementation(project(":feature:video-contact"))
    implementation(project(":feature:list-contact"))
    implementation(project(":feature:identity-login"))
}
