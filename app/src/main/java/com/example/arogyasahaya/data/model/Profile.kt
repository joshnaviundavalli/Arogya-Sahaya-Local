package com.example.arogyasahaya.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profile")
data class Profile(
    @PrimaryKey val id: Int = 1, // Single profile
    val name: String,
    val age: Int,
    val chronicConditions: String,
    val emergencyContact: String
)
