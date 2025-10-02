// Top-level build file where you can add configuration options common to all sub-projects/modules.

plugins {
    // Android application plugin (applied in module, not here)
    alias(libs.plugins.android.application) apply false

    // Kotlin Android plugin (applied in module, not here)
    alias(libs.plugins.kotlin.android) apply false

    // Google Services plugin (applied in app module)
    id("com.google.gms.google-services") version "4.4.3" apply false
}

// Clean task (modern way, avoids deprecation warning)
tasks.register<Delete>("clean") {
    delete(layout.buildDirectory)
}
