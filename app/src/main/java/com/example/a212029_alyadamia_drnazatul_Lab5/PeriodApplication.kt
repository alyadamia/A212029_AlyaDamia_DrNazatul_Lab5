package com.example.a212029_alyadamia_drnazatul_Lab5

import android.app.Application
import com.example.a212029_alyadamia_drnazatul_Lab5.data.AppContainer
import com.example.a212029_alyadamia_drnazatul_Lab5.data.AppDataContainer

class PeriodApplication : Application() {
    /**
     * AppContainer instance digunakan oleh kelas lain untuk mendapatkan repository.
     */
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppDataContainer(this)
    }
}