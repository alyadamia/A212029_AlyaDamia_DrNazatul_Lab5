package com.example.a212029_alyadamia_drnazatul_Lab5.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/**
 * Database class dengan Singleton Instance object mengikut format Lab 5.
 */
@Database(entities = [PeriodEntity::class], version = 1, exportSchema = false)
abstract class PeriodDatabase : RoomDatabase() {
    abstract fun periodDao(): PeriodDao

    companion object {
        @Volatile
        private var Instance: PeriodDatabase? = null

        fun getDatabase(context: Context): PeriodDatabase {
            // Jika Instance bukan null, pulangkan Instance tersebut.
            // Jika null, cipta instans database baru.
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(context, PeriodDatabase::class.java, "period_database")
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { Instance = it }
            }
        }
    }
}