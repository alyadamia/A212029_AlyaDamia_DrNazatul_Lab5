package com.example.a212029_alyadamia_drnazatul_Lab5.data

import android.content.Context

/**
 * Container untuk Dependency Injection di peringkat aplikasi.
 */
interface AppContainer {
    val periodRepository: PeriodRepository
}

/**
 * Implementasi AppContainer yang menyediakan OfflinePeriodRepository.
 */
class AppDataContainer(private val context: Context) : AppContainer {
    override val periodRepository: PeriodRepository by lazy {
        OfflinePeriodRepository(PeriodDatabase.getDatabase(context).periodDao())
    }
}