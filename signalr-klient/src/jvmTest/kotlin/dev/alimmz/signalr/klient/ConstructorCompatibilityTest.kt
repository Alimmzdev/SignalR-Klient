package dev.alimmz.signalr.klient

import kotlin.test.Test

class ConstructorCompatibilityTest {
    @Test
    fun connectionExceptionRetainsPublicNoArgConstructor() {
        // Kotlin 2.5 omits this secondary constructor from the ABI dump.
        ConnectionException::class.java.getConstructor().newInstance()
    }
}
