plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    namespace = "dev.alimmz.demo"
    compileSdk { version = release(37) { minorApiLevel = 1 } }
    defaultConfig {
        minSdk = 24
        targetSdk = 35
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    buildFeatures { compose = true }
    packaging.resources.excludes += "/META-INF/{AL2.0,LGPL2.1}"
}

android.sourceSets.getByName("androidTest").kotlin.directories.add("../integration/runtime")

dependencies {
    implementation(project(":composeApp"))
    implementation(project(":signalr-klient"))
    implementation(libs.activity.compose)
    implementation(libs.ktor.okhttp)
    androidTestImplementation(libs.android.runner)
    androidTestImplementation(libs.android.junit)
}
