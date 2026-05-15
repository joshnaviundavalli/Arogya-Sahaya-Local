package com.example.arogyasahaya.data.dao

import androidx.room.*
import com.example.arogyasahaya.data.model.*
import kotlinx.coroutines.flow.Flow

@Dao
interface HealthDao {
    // Medication
    @Query("SELECT * FROM medications")
    fun getAllMedications(): Flow<List<Medication>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMedication(medication: Medication)

    @Delete
    suspend fun deleteMedication(medication: Medication)

    // Vital Log
    @Query("SELECT * FROM vital_logs ORDER BY timestamp DESC LIMIT 50")
    fun getRecentVitals(): Flow<List<VitalLog>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVitalLog(vitalLog: VitalLog)

    // Health Camps
    @Query("SELECT * FROM health_camps")
    fun getAllHealthCamps(): Flow<List<HealthCamp>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHealthCamp(camp: HealthCamp)

    // Profile
    @Query("SELECT * FROM user_profile WHERE id = 1")
    fun getProfile(): Flow<Profile?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun updateProfile(profile: Profile)
}
