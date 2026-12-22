plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":feature:group-login"))
    implementation(project(":feature:timer-login"))
    implementation(project(":feature:login-login"))
    implementation(project(":feature:audio-login"))
    implementation(project(":feature:log-login"))
    implementation(project(":feature:note-login"))
    implementation(project(":feature:news-login"))
    implementation(project(":feature:todo-login"))
    implementation(project(":feature:status-login"))
    implementation(project(":feature:location-login"))
    implementation(project(":feature:session-login"))
}
