package com.example.smartcampusaccesssystemui.model

/**
 * Base class for all facilities
 */
abstract class Facility(
    val id: String,
    val name: String,
    val requiredAccessLevel: Int
) {

    abstract fun getFacilityType(): String

    open fun getDescription(): String {
        return "${getFacilityType()}: $name (ID: $id, Level: $requiredAccessLevel)"
    }

    fun isAccessibleBy(person: Person): Boolean {
        return person.hasAccessLevel(requiredAccessLevel)
    }

    override fun toString(): String = getDescription()
}