plugins {
    id("com.android.library")
}

android {
    namespace = "com.duolingo.open.rtlviewpager"
    compileSdk = project.libs.versions.app.build.compileSDKVersion.get().toInt()

    defaultConfig {
        minSdk = project.libs.versions.app.build.minimumSDK.get().toInt()
    }

    compileOptions {
        val javaVer = JavaVersion.valueOf(libs.versions.app.build.javaVersion.get().toString())
        sourceCompatibility = javaVer
        targetCompatibility = javaVer
    }
}

dependencies {
    api("androidx.viewpager:viewpager:1.0.0")
}
