package com.example.smartcampusaccesssystemui.model

class Room(
    id: String,
    name: String,
    requiredAccessLevel: Int,
    val roomNumber: String,
    val capacity: Int
) : Facility(id, name, requiredAccessLevel) {
    override fun getFacilityType(): String = "Room"
    override fun getDescription(): String =
        "${super.getDescription()}, Room#: $roomNumber, Capacity: $capacity"
}
