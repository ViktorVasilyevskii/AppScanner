plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "com.vasilevskii.appdangerscanner.feature.apps"
    compileSdk = libs.versions.compileSdk.get().toInt()

    defaultConfig {
        minSdk = libs.versions.minSdk.get().toInt()
    }

    buildFeatures {
        compose = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
}

dependencies {
    api(project(":feature:apps:list"))
    api(project(":feature:apps:details"))
}