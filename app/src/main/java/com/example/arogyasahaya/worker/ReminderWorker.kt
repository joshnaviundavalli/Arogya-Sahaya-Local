package com.example.arogyasahaya.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.arogyasahaya.util.NotificationHelper

class ReminderWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        val medicineName = inputData.getString("medicine_name") ?: "Medicine"
        val dosage = inputData.getString("dosage") ?: "as prescribed"
        
        val notificationHelper = NotificationHelper(applicationContext)
        notificationHelper.showNotification(
            "Time for your medicine!",
            "Please take $medicineName ($dosage)"
        )
        
        return Result.success()
    }
}
