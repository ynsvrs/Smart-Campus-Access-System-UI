package com.example.smartcampusaccesssystemui.model

class Lecturer(
    id: String,
    name: String,
    val department: String,
    val officeNumber: String
) : Person(id, name, "Lecturer") {
    override fun getAccessLevel(): Int = 2
    override fun getDescription(): String = "${super.getDescription()} - Dept: $department, Office: $officeNumber"
}
