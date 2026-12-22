plugins {
    id("awesome.kotlin.plugin")
}

dependencies {
    implementation(project(":core:setting"))
    implementation(project(":core:location-contact"))
    implementation(project(":core:notification-contact"))
    implementation(project(":core:account"))
    implementation(project(":core:search-contact"))
    implementation(project(":core:audio"))
    implementation(project(":core:checkout"))
    implementation(project(":core:document-contact"))
    implementation(project(":core:identity-contact"))
    implementation(project(":core:checkout-contact"))
    implementation(project(":core:note"))
    implementation(project(":core:photo"))
    implementation(project(":core:playlist"))
    implementation(project(":core:log-contact"))
    implementation(project(":core:comment-contact"))
    implementation(project(":core:metric"))
    implementation(project(":core:post"))
    implementation(project(":core:push-contact"))
    implementation(project(":core:file"))
}
