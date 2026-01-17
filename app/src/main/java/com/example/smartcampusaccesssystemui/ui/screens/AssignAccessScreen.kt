package com.example.smartcampusaccesssystemui.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.smartcampusaccesssystemui.model.AccessControlSystem
import com.example.smartcampusaccesssystemui.model.Facility
import com.example.smartcampusaccesssystemui.model.Person

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AssignAccessScreen(
    person: Person,
    facilities: List<Facility>,
    accessSystem: AccessControlSystem,
    onBackClick: () -> Unit
) {
    var refreshKey by remember { mutableStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Assign Access - ${person.name}") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            items(facilities, key = { it.id }) { facility ->
                key(refreshKey) {
                    val hasAccess = accessSystem.canAccess(person, facility)

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (hasAccess) {
                                Color(0xFFE8F5E9) // Light green
                            } else {
                                MaterialTheme.colorScheme.surface
                            }
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = facility.name,
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Text(
                                    text = "Required Level: ${facility.requiredAccessLevel}",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }

                            Button(
                                onClick = {
                                    if (hasAccess) {
                                        accessSystem.revokeAccess(person, facility)
                                    } else {
                                        accessSystem.assignAccess(person, facility)
                                    }
                                    refreshKey++
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (hasAccess) {
                                        MaterialTheme.colorScheme.error
                                    } else {
                                        MaterialTheme.colorScheme.primary
                                    }
                                )
                            ) {
                                Text(if (hasAccess) "Revoke" else "Grant")
                            }
                        }
                    }
                }
            }
        }
    }
}
