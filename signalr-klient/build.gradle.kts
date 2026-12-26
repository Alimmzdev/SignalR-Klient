plugins {
    alias(libs.plugins.dokka)
    kotlin("multiplatform")
    id("com.android.kotlin.multiplatform.library")
    alias(libs.plugins.publish)
}

kotlin {
    explicitApi()
    @OptIn(org.jetbrains.kotlin.gradle.dsl.abi.ExperimentalAbiValidation::class)
    abiValidation()
    jvm()
    android {
        compilerOptions { jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17) }
        namespace = "dev.alimmz.signalr.klient"
        compileSdk = 37
        minSdk = 23
    }
    iosArm64()
    iosSimulatorArm64()
    iosX64()
    wasmJs { browser() }

    sourceSets {
        commonMain.dependencies {
            api(libs.ktor.core)
            api(libs.ktor.websockets)
            api(libs.coroutines.core)
            api(libs.serialization.json)
        }
        jvmTest.dependencies { implementation(libs.ktor.cio) }
        commonTest.dependencies {
            implementation(kotlin("test"))
            implementation(libs.coroutines.test)
        }
    }
}

mavenPublishing {
    publishToMavenCentral()
    if (providers.gradleProperty("releaseVersion").isPresent) {
        signAllPublications()
    }

    pom {
        name.set("SignalR Klient")
        description.set("Kotlin Multiplatform client for ASP.NET Core SignalR using Ktor and coroutines.")
        url.set("https://github.com/Alimmzdev/SignalR-Klient")
        licenses {
            license {
                name.set("Apache License, Version 2.0")
                url.set("https://www.apache.org/licenses/LICENSE-2.0.txt")
            }
        }
        developers {
            developer {
                id.set("Alimmzdev")
                name.set("Ali Mohammadzadeh")
                url.set("https://alimmz.dev")
            }
        }
        scm {
            url.set("https://github.com/Alimmzdev/SignalR-Klient")
            connection.set("scm:git:https://github.com/Alimmzdev/SignalR-Klient.git")
            developerConnection.set("scm:git:ssh://git@github.com/Alimmzdev/SignalR-Klient.git")
        }
    }
}
