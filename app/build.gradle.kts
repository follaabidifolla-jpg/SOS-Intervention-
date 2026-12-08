
plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.sosintervention"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.sosintervention"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
