package com.example.a212029_alyadamia_drnazatul_Lab5.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface PeriodDao {
    // 1. Simpan rekod baru
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(period: PeriodEntity)

    // 2. Kemaskini rekod (untuk fungsi End Period nanti)
    @Update
    suspend fun update(period: PeriodEntity)

    // 3. Ambil semua data rekod haid secara real-time
    @Query("SELECT * from periods ORDER BY id DESC")
    fun getAllPeriods(): Flow<List<PeriodEntity>>

    // 4. Ambil rekod terakhir untuk dipaparkan di MainScreen
    @Query("SELECT * from periods ORDER BY id DESC LIMIT 1")
    fun getLatestPeriod(): Flow<PeriodEntity?>
}