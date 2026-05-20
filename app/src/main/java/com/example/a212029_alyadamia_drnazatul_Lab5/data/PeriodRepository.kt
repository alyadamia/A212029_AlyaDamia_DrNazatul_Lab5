package com.example.a212029_alyadamia_drnazatul_Lab5.data

import kotlinx.coroutines.flow.Flow

/**
 * Repository untuk menguruskan data haid daripada Room database[cite: 15, 52].
 */
interface PeriodRepository {
    // Memerhati semua data secara real-time
    fun getAllPeriodsStream(): Flow<List<PeriodEntity>>

    // Memerhati rekod terakhir sahaja
    fun getLatestPeriodStream(): Flow<PeriodEntity?>

    // Fungsi untuk simpan data [cite: 46]
    suspend fun insertPeriod(period: PeriodEntity)

    // Fungsi untuk kemaskini data [cite: 48]
    suspend fun updatePeriod(period: PeriodEntity)
}

/**
 * Implementasi sebenar repository yang memanggil DAO[cite: 55].
 */
class OfflinePeriodRepository(private val periodDao: PeriodDao) : PeriodRepository {
    override fun getAllPeriodsStream(): Flow<List<PeriodEntity>> = periodDao.getAllPeriods()

    override fun getLatestPeriodStream(): Flow<PeriodEntity?> = periodDao.getLatestPeriod()

    override suspend fun insertPeriod(period: PeriodEntity) = periodDao.insert(period)

    override suspend fun updatePeriod(period: PeriodEntity) = periodDao.update(period)
}