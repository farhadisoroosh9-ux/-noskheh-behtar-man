plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "ir.noskheh.behtarman"
    compileSdk = 35

    defaultConfig {
        applicationId = "ir.noskheh.behtarman"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
