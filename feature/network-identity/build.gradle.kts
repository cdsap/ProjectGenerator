plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":core:event"))
    implementation(project(":core:video"))
    implementation(project(":core:timer"))
    implementation(project(":core:message"))
    implementation(project(":core:task"))
    implementation(project(":core:alarm-contact"))
    implementation(project(":core:todo"))
    implementation(project(":core:share-contact"))
    implementation(project(":core:weather"))
    implementation(project(":core:analytics"))
}
