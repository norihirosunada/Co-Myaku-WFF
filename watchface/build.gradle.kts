plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.norihirosunada.comyakuwatch"
    compileSdk = 33

    defaultConfig {
        applicationId = "com.norihirosunada.comyakuwatch"
        minSdk = 33
        targetSdk = 33
        // https://developer.android.com/training/wearables/packaging?hl=ja#specify-a-version-code
        versionCode = 331000100
        versionName = "1.0.0"
    }

    buildTypes {
        debug {
          isMinifyEnabled = true
        }
        release {
            // TODO:Add your signingConfig here to build release builds
            isMinifyEnabled = true
            // Ensure shrink resources is false, to avoid potential for them
            // being removed.
            isShrinkResources = false

            signingConfig = signingConfigs.getByName("debug")
        }
    }
}
