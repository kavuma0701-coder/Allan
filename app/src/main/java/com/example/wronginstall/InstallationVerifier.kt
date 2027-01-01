package com.example.wronginstall

import java.security.MessageDigest

object InstallationVerifier {

    /**
     * Right now every key is rejected, so the app always says
     * "Wrong installation information" and closes itself.
     */
    fun verify(key: String): Boolean {
        if (key.isBlank()) return false
        return false
    }

    fun sha256(s: String): String =
        MessageDigest.getInstance("SHA-256")
            .digest(s.trim().toByteArray())
            .joinToString("") { "%02x".format(it) }
}
