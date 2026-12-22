plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":feature:event-login"))
    implementation(project(":feature:forecast-contact"))
    implementation(project(":feature:search-identity"))
    implementation(project(":feature:login-identity"))
    implementation(project(":feature:todo-login"))
    implementation(project(":feature:timer-login"))
    implementation(project(":feature:sync-identity"))
    implementation(project(":feature:weather-login"))
    implementation(project(":feature:push-identity"))
}
