plugins {
    alias(libs.plugins.kmp) apply false
    alias(libs.plugins.compiler) apply false
    alias(libs.plugins.jvm) apply false
    alias(libs.plugins.serialization) apply false
    alias(libs.plugins.android.kmp) apply false
}

allprojects {
    group = "dev.alimmz"
    version = providers.gradleProperty("releaseVersion").getOrElse("1.0.0-RC1-SNAPSHOT")
}
