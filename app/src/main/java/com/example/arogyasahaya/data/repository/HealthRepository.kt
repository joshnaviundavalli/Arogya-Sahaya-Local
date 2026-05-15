package com.example.arogyasahaya.data.repository

import com.example.arogyasahaya.data.dao.HealthDao
import com.example.arogyasahaya.data.model.*
import kotlinx.coroutines.flow.Flow

class HealthRepository(private val healthDao: HealthDao) {
    val allMedications: Flow<List<Medication>> = healthDao.getAllMedications()
    val recentVitals: Flow<List<VitalLog>> = healthDao.getRecentVitals()
    val allHealthCamps: Flow<List<HealthCamp>> = healthDao.getAllHealthCamps()
    val profile: Flow<Profile?> = healthDao.getProfile()

    suspend fun insertMedication(medication: Medication) = healthDao.insertMedication(medication)
    suspend fun deleteMedication(medication: Medication) = healthDao.deleteMedication(medication)
    
    suspend fun insertVitalLog(vitalLog: VitalLog) = healthDao.insertVitalLog(vitalLog)
    
    suspend fun insertHealthCamp(camp: HealthCamp) = healthDao.insertHealthCamp(camp)
    
    suspend fun updateProfile(profile: Profile) = healthDao.updateProfile(profile)
}
