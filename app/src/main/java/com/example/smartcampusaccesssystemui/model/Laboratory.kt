package com.example.smartcampusaccesssystemui.model

class Laboratory(
    id: String,
    name: String,
    requiredAccessLevel: Int,
    val labNumber: String,
    val equipment: List<String>
) : Facility(id, name, requiredAccessLevel) {
    override fun getFacilityType(): String = "Laboratory"
    override fun getDescription(): String =
        "${super.getDescription()}, Lab#: $labNumber, Equipment: ${equipment.size} items"
}
