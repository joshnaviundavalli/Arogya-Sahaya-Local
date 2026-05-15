package com.example.arogyasahaya.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.arogyasahaya.data.model.VitalLog
import com.example.arogyasahaya.ui.HealthViewModel
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun VitalLogScreen(viewModel: HealthViewModel) {
    val vitals by viewModel.vitals.collectAsState()
    var systolic by remember { mutableStateOf("") }
    var diastolic by remember { mutableStateOf("") }
    var heartRate by remember { mutableStateOf("") }

    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        item {
            Text("Health Vitals", style = MaterialTheme.typography.displayLarge)
        }

        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Enter Today's Reading", style = MaterialTheme.typography.headlineMedium)
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = systolic,
                            onValueChange = { systolic = it },
                            label = { Text("Sys BP") },
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedTextField(
                            value = diastolic,
                            onValueChange = { diastolic = it },
                            label = { Text("Dia BP") },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    OutlinedTextField(
                        value = heartRate,
                        onValueChange = { heartRate = it },
                        label = { Text("Heart Rate (BPM)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Button(
                        onClick = {
                            if (systolic.isNotBlank() && diastolic.isNotBlank()) {
                                viewModel.addVitalLog(VitalLog(
                                    systolicBP = systolic.toIntOrNull() ?: 120,
                                    diastolicBP = diastolic.toIntOrNull() ?: 80,
                                    heartRate = heartRate.toIntOrNull() ?: 70
                                ))
                                systolic = ""; diastolic = ""; heartRate = ""
                            }
                        },
                        modifier = Modifier.fillMaxWidth().height(60.dp)
                    ) {
                        Text("SAVE LOG", style = MaterialTheme.typography.headlineMedium)
                    }
                }
            }
        }

        item {
            Text("7-Day Trend", style = MaterialTheme.typography.headlineMedium)
            VitalsTrendChart(vitals)
        }

        item {
            Text("Recent Log History", style = MaterialTheme.typography.headlineMedium, modifier = Modifier.padding(top = 16.dp))
        }

        val dateFormat = SimpleDateFormat("MMM dd, hh:mm a", Locale.getDefault())
        items(vitals.sortedByDescending { it.timestamp }) { log ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text("BP: ${log.systolicBP} / ${log.diastolicBP} mmHg", style = MaterialTheme.typography.titleMedium)
                        Text("Heart Rate: ${log.heartRate} BPM", style = MaterialTheme.typography.bodyMedium)
                    }
                    Text(
                        text = dateFormat.format(Date(log.timestamp)),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
fun VitalsTrendChart(vitals: List<VitalLog>) {
    val dateFormat = SimpleDateFormat("MMM dd", Locale.getDefault())
    val groupedVitals = vitals.sortedBy { it.timestamp }
        .groupBy { dateFormat.format(Date(it.timestamp)) }
        .map { (dateStr, logs) -> Pair(dateStr, logs.last()) }
        .takeLast(7)

    AndroidView(
        factory = { context ->
            LineChart(context).apply {
                description.isEnabled = false
                setTouchEnabled(false)
                isDragEnabled = false
                setScaleEnabled(false)
                setPinchZoom(false)
                xAxis.position = XAxis.XAxisPosition.BOTTOM
                xAxis.setDrawGridLines(false)
                axisRight.isEnabled = false
            }
        },
        update = { chart ->
            val entries = groupedVitals.mapIndexed { index, pair ->
                Entry(index.toFloat(), pair.second.systolicBP.toFloat())
            }
            
            val dates = groupedVitals.map { it.first }
            chart.xAxis.valueFormatter = IndexAxisValueFormatter(dates)
            chart.xAxis.granularity = 1f
            chart.xAxis.isGranularityEnabled = true

            if (entries.isNotEmpty()) {
                val dataSet = LineDataSet(entries, "Systolic BP").apply {
                    color = android.graphics.Color.BLUE
                    setCircleColor(android.graphics.Color.BLUE)
                    lineWidth = 3f
                    circleRadius = 5f
                    valueTextSize = 12f
                }
                chart.data = LineData(dataSet)
                chart.invalidate()
            } else {
                chart.clear()
            }
        },
        modifier = Modifier.fillMaxWidth().height(250.dp)
    )
}
