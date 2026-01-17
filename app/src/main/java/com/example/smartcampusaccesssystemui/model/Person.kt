package com.example.smartcampusaccesssystemui.model

abstract class Person(
    val id: String,
    val name: String,
    val role: String
) {
    abstract fun getAccessLevel(): Int

    open fun getDescription(): String {
        return "[$role] $name (ID: $id)"
    }

    fun hasAccessLevel(requiredLevel: Int): Boolean {
        return getAccessLevel() >= requiredLevel
    }

    override fun toString(): String = getDescription()
}