// Top-level build file
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.ksp) apply false
}

// Gantikan task clean lama dengan yang ini
tasks.register<Delete>("clean") {
    delete(rootProject.layout.buildDirectory)
}