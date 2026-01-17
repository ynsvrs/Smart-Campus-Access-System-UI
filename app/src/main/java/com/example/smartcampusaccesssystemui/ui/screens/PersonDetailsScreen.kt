package com.example.smartcampusaccesssystemui.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.smartcampusaccesssystemui.model.AccessControlSystem
import com.example.smartcampusaccesssystemui.model.Person

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PersonDetailsScreen(
    person: Person,
    accessSystem: AccessControlSystem,
    onBackClick: () -> Unit,
    onAssignClick: () -> Unit
) {
    val accessRules = remember(person.id) {
        accessSystem.getRulesForPerson(person)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(person.name) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAssignClick) {
                Text("Assign")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = person.name,
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Spacer(Modifier.height(8.dp))
                    Text("Role: ${person.role}")
                    Text("Access Level: ${person.getAccessLevel()}")
                }
            }

            Spacer(Modifier.height(16.dp))

            Text(
                "Assigned Access Permissions:",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(Modifier.height(8.dp))

            if (accessRules.isEmpty()) {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "No access permissions assigned yet.",
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            } else {
                LazyColumn {
                    items(accessRules) { rule ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = rule.facility.name,
                                        style = MaterialTheme.typography.bodyLarge
                                    )
                                    Text(
                                        text = rule.facility.getFacilityType(),
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                                Text(
                                    text = rule.getAccessStatus(),
                                    color = Color(0xFF4CAF50)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}