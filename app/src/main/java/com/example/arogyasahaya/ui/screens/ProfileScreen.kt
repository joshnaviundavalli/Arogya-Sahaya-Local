package com.example.arogyasahaya.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.arogyasahaya.data.model.Profile
import com.example.arogyasahaya.ui.HealthViewModel
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType

@Composable
fun ProfileScreen(viewModel: HealthViewModel) {
    val profile by viewModel.profile.collectAsState()
    
    var name by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var conditions by remember { mutableStateOf("") }
    var contact by remember { mutableStateOf("") }
    var isEditing by remember { mutableStateOf(false) }

    LaunchedEffect(profile) {
        profile?.let {
            name = it.name
            age = it.age.toString()
            conditions = it.chronicConditions
            contact = it.emergencyContact
        }
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Your Profile", style = MaterialTheme.typography.displayLarge, modifier = Modifier.padding(bottom = 16.dp))
        
        Column(modifier = Modifier.weight(1f).verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            if (isEditing) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it.filter { char -> char.isLetter() || char.isWhitespace() } },
                    label = { Text("Your Name") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
                )
                OutlinedTextField(
                    value = age,
                    onValueChange = { age = it.filter { char -> char.isDigit() } },
                    label = { Text("Your Age") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )
                OutlinedTextField(
                    value = conditions,
                    onValueChange = { conditions = it.filter { char -> char.isLetterOrDigit() || char.isWhitespace() || char == ',' } },
                    label = { Text("Health Conditions (e.g. Diabetes)") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 3
                )
                OutlinedTextField(
                    value = contact,
                    onValueChange = { contact = it.filter { char -> char.isDigit() }.take(10) },
                    label = { Text("Emergency Phone Number") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    isError = contact.isNotEmpty() && contact.length < 10,
                    supportingText = {
                        if (contact.isNotEmpty() && contact.length < 10) {
                            Text("Must be exactly 10 digits")
                        }
                    }
                )
            } else {
                ProfileDetailCard(label = "Name", value = name)
                ProfileDetailCard(label = "Age", value = age)
                ProfileDetailCard(label = "Health Conditions", value = conditions)
                ProfileDetailCard(label = "Emergency Phone Number", value = contact)
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        if (isEditing) {
            Button(
                onClick = {
                    viewModel.updateProfile(Profile(
                        name = name,
                        age = age.toIntOrNull() ?: 0,
                        chronicConditions = conditions,
                        emergencyContact = contact
                    ))
                    isEditing = false
                },
                modifier = Modifier.fillMaxWidth().height(70.dp),
                enabled = contact.isEmpty() || contact.length == 10
            ) {
                Text("SAVE PROFILE", style = MaterialTheme.typography.headlineMedium)
            }
        } else {
            Button(
                onClick = {
                    isEditing = true
                },
                modifier = Modifier.fillMaxWidth().height(70.dp)
            ) {
                Text("EDIT PROFILE", style = MaterialTheme.typography.headlineMedium)
            }
        }
    }
}

@Composable
fun ProfileDetailCard(label: String, value: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = if (value.isBlank()) "Not specified" else value,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}
