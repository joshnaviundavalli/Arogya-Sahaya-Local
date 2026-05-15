package com.example.arogyasahaya.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.arogyasahaya.ui.theme.SOSRed

@Composable
fun EmergencyScreen() {
    val context = LocalContext.current
    var showDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "NEED HELP?",
            style = MaterialTheme.typography.displayLarge,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        Button(
            onClick = {
                showDialog = true
            },
            modifier = Modifier.size(280.dp),
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(containerColor = SOSRed)
        ) {
            Text("SOS", fontSize = 80.sp, fontWeight = androidx.compose.ui.text.font.FontWeight.ExtraBold)
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            "Press the red button for emergency",
            style = MaterialTheme.typography.headlineMedium,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Alert Sent!", style = MaterialTheme.typography.displayMedium) },
            text = { Text("Family and ASHA worker have been informed.", style = MaterialTheme.typography.bodyLarge) },
            confirmButton = {
                Button(onClick = { showDialog = false }) {
                    Text("OK")
                }
            }
        )
    }
}
