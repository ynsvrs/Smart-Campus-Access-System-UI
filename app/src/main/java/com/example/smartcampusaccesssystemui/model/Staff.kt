package com.example.smartcampusaccesssystemui.model

class Staff(
    id: String,
    name: String,
    val position: String,
    val isAdmin: Boolean = false
) : Person(id, name, "Staff") {
    override fun getAccessLevel(): Int = if (isAdmin) 4 else 3
    override fun getDescription(): String {
        val adminTag = if (isAdmin) " [ADMIN]" else ""
        return "${super.getDescription()} - Position: $position$adminTag"
    }
}
