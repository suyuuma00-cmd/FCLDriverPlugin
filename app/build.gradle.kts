plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.jetbrains.kotlin.android)
}

android {
    namespace = "com.mio.plugin.renderer"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.mio.plugin.renderer"
        minSdk = 31
        targetSdk = 34
        versionCode = 1
        versionName = "27.0.0-devel-r10"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
        configureEach {
            // App name
            resValue("string", "app_name", "PanVK Mali 27.0.0")

            // Package name suffix
            applicationIdSuffix = ".panvk270r10"

            // Driver name displayed in FCL
            manifestPlaceholders["driver"] = "PanVK Mali 27.0.0-devel-r10"

            // Vulkan driver library
            manifestPlaceholders["driverLib"] = "libvulkan_panfrost.so"

            // GPU family
            manifestPlaceholders["driverGpu"] = "mali"
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

    kotlinOptions {
        jvmTarget = "1.8"
    }
}

dependencies {
}
