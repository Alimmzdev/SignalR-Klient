plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "dev.alimmz.demo"
    compileSdk = 37
    defaultConfig {
        minSdk = 23
        targetSdk = 35
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    sourceSets.getByName("androidTest").java.srcDir("../integration/runtime")
    buildFeatures { compose = true }
    packaging.resources.excludes += "/META-INF/{AL2.0,LGPL2.1}"
}

dependencies {
    implementation(project(":composeApp"))
    implementation(project(":signalr-klient"))
    implementation(libs.activity.compose)
    implementation(libs.ktor.okhttp)
    androidTestImplementation(libs.android.runner)
    androidTestImplementation(libs.android.junit)
}
