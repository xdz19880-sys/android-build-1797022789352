plugins { id("com.android.application") }

android {
    namespace = "com.titanai.offline"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.titanai.offline"
        minSdk = 26
        targetSdk = 35
        versionCode = 26
        versionName = "7.5.0"
    }
    buildFeatures { buildConfig = true }
    packaging { jniLibs { useLegacyPackaging = true } }
}
