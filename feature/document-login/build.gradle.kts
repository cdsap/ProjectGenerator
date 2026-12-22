plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":core:account-contact"))
    implementation(project(":core:metric-contact"))
    implementation(project(":core:checkout-contact"))
    implementation(project(":core:file"))
    implementation(project(":core:video"))
    implementation(project(":core:podcast"))
}
