plugins { kotlin("multiplatform") }

kotlin {
    wasmJs {
        browser {
            testTask { useKarma { useChromeHeadless() } }
        }
    }
    sourceSets {
        wasmJsTest {
            kotlin.srcDir("../integration/runtime")
            dependencies {
                implementation(project(":signalr-klient"))
                implementation(kotlin("test"))
                implementation(libs.ktor.js)
                implementation(libs.coroutines.test)
            }
        }
    }
}
