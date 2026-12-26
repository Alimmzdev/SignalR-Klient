plugins {
    kotlin("multiplatform")
    id("com.android.kotlin.multiplatform.library")
    alias(libs.plugins.compose)
    id("org.jetbrains.kotlin.plugin.compose")
}

kotlin {
    android {
        compilerOptions { jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17) }
        namespace = "dev.alimmz.demo.shared"
        compileSdk { version = release(37) { minorApiLevel = 1 } }
        minSdk = 24
    }
    jvm("desktop")
    sourceSets {
        commonMain.dependencies {
            implementation(project(":signalr-klient"))
            implementation(libs.material3)
            implementation(libs.composeUi)
            implementation(libs.foundation)
        }
        getByName("desktopMain") {
            dependencies {
                implementation(libs.ktor.cio)
                implementation(libs.coroutines.swing)
            }
        }
    }
}

compose.desktop {
    application { mainClass = "dev.alimmz.demo.DesktopKt" }
}
