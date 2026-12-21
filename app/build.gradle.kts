plugins {
    id("com.android.application")
}

android {
    namespace = "com.agy"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.agy"
        minSdk = 24
        targetSdk = 28
        versionCode = 17
        versionName = "2.4.1"

        buildConfigField("int", "PORT", "45158")
        buildConfigField("int", "PORT_DEV", "45158")
        buildConfigField("int", "GATEWAY_PORT", "45161")
        buildConfigField("String", "CORE_VERSION", "\"2.11.0\"")
        buildConfigField("String", "APP_VERSION_NAME", "\"2.4.1\"")
        buildConfigField("int", "APP_VERSION_CODE", "17")
        buildConfigField("String", "OAUTH_SCHEME", "\"antigravity\"")
        buildConfigField("String", "APP_NAME", "\"Antigravity\"")
        buildConfigField("int", "MIN_API", "24")
        buildConfigField("int", "TARGET_SDK", "28")
    }

    signingConfigs {
        create("debugConfig") {
            storeFile = file("${rootDir}/debug.keystore")
            storePassword = "android"
            keyAlias = "androiddebugkey"
            keyPassword = "android"
        }
    }

    buildTypes {
        debug {
            signingConfig = signingConfigs.getByName("debugConfig")
        }
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("debugConfig")
        }
    }

    buildFeatures {
        buildConfig = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    packaging {
        jniLibs {
            useLegacyPackaging = true
        }
    }
}

dependencies {
}
