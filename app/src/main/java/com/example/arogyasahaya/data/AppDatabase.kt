package com.example.arogyasahaya.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.arogyasahaya.data.dao.HealthDao
import com.example.arogyasahaya.data.model.*

@Database(entities = [Medication::class, VitalLog::class, HealthCamp::class, Profile::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun healthDao(): HealthDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "arogya_sahaya_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
