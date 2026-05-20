package com.example.a212029_alyadamia_drnazatul_Lab5.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "periods")
data class PeriodEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val startDate: String,
    val estimatedEndDate: String,
    val actualEndDate: String? = null,
    val nextPeriodEstimate: String? = null
)