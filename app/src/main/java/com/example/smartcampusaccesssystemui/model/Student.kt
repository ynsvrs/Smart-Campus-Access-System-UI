package com.example.smartcampusaccesssystemui.model

class Student(
    id: String,
    name: String,
    val major: String,
    val year: Int
) : Person(id, name, "Student") {
    override fun getAccessLevel(): Int = 1
    override fun getDescription(): String = "${super.getDescription()} - Year $year, Major: $major"
}
