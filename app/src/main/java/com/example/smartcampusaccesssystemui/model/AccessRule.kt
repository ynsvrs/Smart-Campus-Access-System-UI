package com.example.smartcampusaccesssystemui.model

import android.os.Build
import androidx.annotation.RequiresApi
import java.time.LocalDateTime

class AccessRule(
    val person: Person,
    val facility: Facility,
    private var isGranted: Boolean = true
) {
    fun isActive(): Boolean = isGranted

    fun grant() {
        isGranted = true
    }

    fun revoke() {
        isGranted = false
    }

    fun getAccessStatus(): String {
        return if (isGranted) "GRANTED" else "REVOKED"
    }
}