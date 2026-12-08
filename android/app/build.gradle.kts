plugins {
    id("com.android.application")
    id("kotlin-android")
    // The Flutter Gradle Plugin must be applied after the Android and Kotlin Gradle plugins.
    id("dev.flutter.flutter-gradle-plugin")
}

android {
    namespace = "com.pixelfix.pixelfix"
    compileSdk = flutter.compileSdkVersion
    ndkVersion = flutter.ndkVersion

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    kotlinOptions {
        jvmTarget = JavaVersion.VERSION_11.toString()
    }

    defaultConfig {
        applicationId = "com.pixelfix.pixelfix"
        // You can update the following values to match your application needs.
        // For more information, see: https://flutter.dev/to/review-gradle-config.
        minSdk = maxOf(24, flutter.minSdkVersion)
        targetSdk = flutter.targetSdkVersion
        versionCode = flutter.versionCode
        versionName = flutter.versionName
    }

    // .tflite files stay compressed in the APK (about 4 MB smaller): ModelRegistry copies them
    // to a real file on first use and opens them from there, so memory-mapping the asset is not needed.

    buildTypes {
        release {
            // Debug keys keep `flutter run --release` working for a college demo build.
            signingConfig = signingConfigs.getByName("debug")
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }
}

flutter {
    source = "../.."
}

// tflite_flutter pins LiteRT 1.4.0, which cannot run MI-GAN ("Input tensor 137 lacks data").
configurations.all {
    resolutionStrategy {
        force("com.google.ai.edge.litert:litert:1.4.2", "com.google.ai.edge.litert:litert-gpu:1.4.2")
    }
}
