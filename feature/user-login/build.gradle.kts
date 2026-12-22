plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":core:cart"))
    implementation(project(":core:checkout"))
    implementation(project(":core:file"))
    implementation(project(":core:event-contact"))
    implementation(project(":core:identity"))
    implementation(project(":core:session"))
    implementation(project(":core:analytics"))
}
