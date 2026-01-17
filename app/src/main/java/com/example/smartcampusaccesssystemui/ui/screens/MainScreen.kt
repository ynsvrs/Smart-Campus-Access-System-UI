package com.example.smartcampusaccesssystemui.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.smartcampusaccesssystemui.model.Person

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    people: List<Person>,
    onPersonClick: (Person) -> Unit,
    onFacilitiesClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Smart Campus Access") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onFacilitiesClick) {
                Text("Facilities")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            items(people) { person ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable { onPersonClick(person) }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = person.name,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = person.getDescription(),
                            style = MaterialTheme.typography.bodySmall
                        )
                        Text(
                            text = "Access Level: ${person.getAccessLevel()}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}

