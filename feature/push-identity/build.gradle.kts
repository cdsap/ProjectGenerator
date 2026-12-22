plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":core:location"))
    implementation(project(":core:user-contact"))
    implementation(project(":core:article"))
    implementation(project(":core:gallery"))
    implementation(project(":core:push-contact"))
    implementation(project(":core:document-contact"))
    implementation(project(":core:photo"))
    implementation(project(":core:metric"))
    implementation(project(":core:account-contact"))
    implementation(project(":core:status"))
    implementation(project(":core:todo"))
    implementation(project(":core:identity"))
    implementation(project(":core:task-contact"))
    implementation(project(":core:account"))
    implementation(project(":core:feed"))
    implementation(project(":core:timer-contact"))
}
