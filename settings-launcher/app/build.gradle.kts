plugins {
    id("com.android.application")
}

android {
    namespace = "com.cytech.settingslauncher"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.cytech.settingslauncher"
        minSdk = 23
        targetSdk = 28
        versionCode = 3
        versionName = "1.2"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
