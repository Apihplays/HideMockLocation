plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "io.github.auag0.hidemocklocation"
    compileSdk = 36
    defaultConfig {
        applicationId = "io.github.auag0.hidemocklocation"
        minSdk = 26
        targetSdk = 36
        versionCode = 11
        versionName = "2.3.1"
    }
    signingConfigs {
        create("release") {
            storeFile = File(projectDir, "release-keystore.jks")
            val sp = System.getenv("storePassword")
            storePassword = if (sp.isNullOrEmpty()) "android" else sp
            val ka = System.getenv("keyAlias")
            keyAlias = if (ka.isNullOrEmpty()) "androiddebugkey" else ka
            val kp = System.getenv("keyPassword")
            keyPassword = if (kp.isNullOrEmpty()) "android" else kp
        }
    }
    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            signingConfig = signingConfigs.getByName("release")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
    packaging {
        resources {
            excludes.add("**/kotlin/**")
            excludes.add("kotlin-tooling-metadata.json")
        }
    }
}

dependencies {
    compileOnly(libs.libxposed.api)
}