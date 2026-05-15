package com.example.arogyasahaya.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.arogyasahaya.data.model.HealthCamp
import com.example.arogyasahaya.ui.HealthViewModel

@Composable
fun ASHAConnectScreen(viewModel: HealthViewModel) {
    val camps by viewModel.healthCamps.collectAsState()

    // Add simulated data if empty
    LaunchedEffect(camps) {
        if (camps.isEmpty()) {
            viewModel.addHealthCamp(HealthCamp(id = 1, title = "Eye Checkup Camp", date = "May 10, 2026", location = "Panchayat Hall", description = "Free eye testing and glasses distribution."))
            viewModel.addHealthCamp(HealthCamp(id = 2, title = "ASHA Worker Visit", date = "May 12, 2026", location = "Your Home", description = "Monthly health checkup and medicine refill."))
        }
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Health Camps", style = MaterialTheme.typography.displayLarge, modifier = Modifier.padding(bottom = 16.dp))
        
        LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            val uniqueCamps = camps.distinctBy { it.title }
            items(uniqueCamps) { camp ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = camp.title, style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.primary)
                        Text(text = "Date: ${camp.date}", style = MaterialTheme.typography.bodyLarge, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold)
                        Text(text = "Where: ${camp.location}", style = MaterialTheme.typography.bodyLarge)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(text = camp.description, style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
        }
    }
}
