package com.example.smartcampusaccesssystemui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.smartcampusaccesssystemui.model.*
import com.example.smartcampusaccesssystemui.ui.screens.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // People
        val sung = Student("S001", "Park Sunghoon", "Computer Science", 2)
        val nar = Student("S002", "Naruto Uzmaki", "Sports", 3)
        val drStrange = Lecturer("L001", "Dr. Strange", "Astro Physics", "CS-301")
        val sak = Staff("ST001", "Sakura Haruno", "IT Support", false)
        val michael = Staff("ST002", "Michael Chen", "Security", true)

        val people = listOf(sung, nar, drStrange, sak, michael)

        // Facilities
        val mainBuilding = Building("B001", "Main Building", 1, "123 Campus Drive")
        val lecture101 = Room("R001", "Lecture Hall 101", 1, "101", 150)
        val lab301 = Laboratory("LAB001", "Computer Lab 301", 2, "301",
            listOf("Computers", "3D Printers", "Servers"))
        val serverRoom = Room("R999", "Server Room", 3, "999", 10)

        val facilities = listOf(mainBuilding, lecture101, lab301, serverRoom)

        // Access Control System
        val accessSystem = AccessControlSystem()

        setContent {
            MaterialTheme {
                val navController = rememberNavController()

                NavHost(navController, startDestination = "main") {
                    // Main Screen
                    composable("main") {
                        MainScreen(
                            people = people,
                            onPersonClick = { person ->
                                navController.navigate("details/${person.id}")
                            },
                            onFacilitiesClick = {
                                navController.navigate("facilities")
                            }
                        )
                    }

                    // Person Details Screen
                    composable("details/{personId}") { backStackEntry ->
                        val personId = backStackEntry.arguments?.getString("personId")
                        val person = people.find { it.id == personId }

                        if (person != null) {
                            PersonDetailsScreen(
                                person = person,
                                accessSystem = accessSystem,
                                onBackClick = {
                                    navController.popBackStack()
                                },
                                onAssignClick = {
                                    navController.navigate("assign/${person.id}")
                                }
                            )
                        }
                    }

                    // Facilities Screen
                    composable("facilities") {
                        FacilitiesScreen(
                            facilities = facilities,
                            onBackClick = {
                                navController.popBackStack()
                            }
                        )
                    }

                    // Assign Access Screen
                    composable("assign/{personId}") { backStackEntry ->
                        val personId = backStackEntry.arguments?.getString("personId")
                        val person = people.find { it.id == personId }

                        if (person != null) {
                            AssignAccessScreen(
                                person = person,
                                facilities = facilities,
                                accessSystem = accessSystem,
                                onBackClick = {
                                    navController.popBackStack()
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}