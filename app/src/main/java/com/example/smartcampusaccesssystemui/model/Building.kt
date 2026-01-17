package com.example.smartcampusaccesssystemui.model

class Building(
    id: String,
    name: String,
    requiredAccessLevel: Int,
    val address: String
) : Facility(id, name, requiredAccessLevel) {

    private val rooms = mutableListOf<Room>()
    fun addRoom(room: Room) = rooms.add(room)
    fun getRooms(): List<Room> = rooms.toList()
    fun getRoomCount(): Int = rooms.size
    override fun getFacilityType(): String = "Building"
    override fun getDescription(): String =
        "${super.getDescription()}, Address: $address, Rooms: ${getRoomCount()}"
}
