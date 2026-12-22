plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":core:article"))
    implementation(project(":core:account-contact"))
    implementation(project(":core:account"))
    implementation(project(":core:group"))
    implementation(project(":core:log-contact"))
    implementation(project(":core:playlist"))
    implementation(project(":core:map"))
    implementation(project(":core:calendar-contact"))
    implementation(project(":core:cart"))
}
