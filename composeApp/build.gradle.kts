plugins {
    kotlin("multiplatform")
    id("com.android.kotlin.multiplatform.library")
    alias(libs.plugins.compose)
    id("org.jetbrains.kotlin.plugin.compose")
}

kotlin {
    android {
        namespace = "dev.alimmz.demo.shared"
        compileSdk = 37
        minSdk = 23
    }
    jvm("desktop")
    sourceSets {
        commonMain.dependencies {
            implementation(project(":signalr-klient"))
            implementation(libs.material3)
        }
        val desktopMain by getting {
            dependencies {
                implementation(compose.desktop.currentOs)
                implementation(libs.ktor.cio)
                implementation(libs.coroutines.swing)
            }
        }
    }
}

compose.desktop {
    application { mainClass = "dev.alimmz.demo.DesktopKt" }
}
