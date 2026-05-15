package com.example.arogyasahaya.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "health_camps")
data class HealthCamp(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val date: String,
    val location: String,
    val description: String
)
