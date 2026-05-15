package com.example.arogyasahaya.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "vital_logs")
data class VitalLog(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val systolicBP: Int,
    val diastolicBP: Int,
    val heartRate: Int,
    val timestamp: Long = System.currentTimeMillis()
)
