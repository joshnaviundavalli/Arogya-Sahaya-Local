package com.example.arogyasahaya.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "medications")
data class Medication(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val dosage: String,
    val timeSlot: String, // Morning, Afternoon, Night
    val hour: Int,
    val minute: Int,
    val isActive: Boolean = true
)
