plugins {
    id("com.android.application") version "9.4.0"
}
android {
    namespace = "ru.okurusuma.mobilequiz"
    compileSdk = 37
    defaultConfig {
        applicationId = "ru.okurusuma.mobilequiz"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }
}

dependencies {
    implementation("androidx.constraintlayout:constraintlayout:2.2.1")
}
