plugins {
    kotlin("jvm")
    kotlin("plugin.serialization")
    application
}
dependencies {
    implementation(project(":signalr-klient"))
    implementation(libs.ktor.cio)
}
application { mainClass.set("MainKt") }
