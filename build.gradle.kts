plugins {
    alias(libs.plugins.kotlin.multiplatform) apply false
}

tasks.register<Delete>(name = "clean") {
    delete(rootProject.layout.buildDirectory)
}
