package com.example.arogyasahaya.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.work.*
import com.example.arogyasahaya.data.AppDatabase
import com.example.arogyasahaya.data.model.*
import com.example.arogyasahaya.data.repository.HealthRepository
import com.example.arogyasahaya.worker.ReminderWorker
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit

class HealthViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: HealthRepository
    val medications: StateFlow<List<Medication>>
    val vitals: StateFlow<List<VitalLog>>
    val profile: StateFlow<Profile?>
    val healthCamps: StateFlow<List<HealthCamp>>

    init {
        val dao = AppDatabase.getDatabase(application).healthDao()
        repository = HealthRepository(dao)
        
        medications = repository.allMedications.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
        vitals = repository.recentVitals.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
        profile = repository.profile.stateIn(viewModelScope, SharingStarted.Lazily, null)
        healthCamps = repository.allHealthCamps.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
    }

    fun addMedication(medication: Medication) {
        viewModelScope.launch {
            repository.insertMedication(medication)
            scheduleReminder(medication)
        }
    }

    fun deleteMedication(medication: Medication) {
        viewModelScope.launch {
            repository.deleteMedication(medication)
            val workManager = WorkManager.getInstance(getApplication())
            workManager.cancelUniqueWork("med_${medication.id}")
        }
    }

    fun addVitalLog(vitalLog: VitalLog) {
        viewModelScope.launch {
            repository.insertVitalLog(vitalLog)
        }
    }

    fun updateProfile(profile: Profile) {
        viewModelScope.launch {
            repository.updateProfile(profile)
        }
    }
    
    fun addHealthCamp(camp: HealthCamp) {
        viewModelScope.launch {
            repository.insertHealthCamp(camp)
        }
    }

    private fun scheduleReminder(medication: Medication) {
        val workManager = WorkManager.getInstance(getApplication())
        val inputData = workDataOf(
            "medicine_name" to medication.name,
            "dosage" to medication.dosage
        )
        
        val now = java.util.Calendar.getInstance()
        val calculatedHour = when (medication.timeSlot) {
            "Morning" -> if (medication.hour == 12) 0 else medication.hour
            else -> if (medication.hour == 12) 12 else medication.hour + 12
        }

        val target = java.util.Calendar.getInstance().apply {
            set(java.util.Calendar.HOUR_OF_DAY, calculatedHour)
            set(java.util.Calendar.MINUTE, medication.minute)
            set(java.util.Calendar.SECOND, 0)
            set(java.util.Calendar.MILLISECOND, 0)
        }
        
        if (target.before(now)) {
            target.add(java.util.Calendar.DAY_OF_YEAR, 1)
        }
        
        val delayInMs = target.timeInMillis - now.timeInMillis

        val reminderRequest = OneTimeWorkRequestBuilder<ReminderWorker>()
            .setInputData(inputData)
            .setInitialDelay(delayInMs, TimeUnit.MILLISECONDS)
            .build()
            
        workManager.enqueueUniqueWork(
            "med_${medication.id}",
            ExistingWorkPolicy.REPLACE,
            reminderRequest
        )
    }
}
