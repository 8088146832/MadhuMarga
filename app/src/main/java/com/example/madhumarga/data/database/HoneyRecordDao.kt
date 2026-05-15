package com.example.madhumarga.data.database

import androidx.room.*
import com.example.madhumarga.data.model.HoneyRecord
import kotlinx.coroutines.flow.Flow

@Dao
interface HoneyRecordDao {

    @Query("SELECT * FROM honey_records WHERE hiveId = :hiveId ORDER BY recordedAt DESC")
    fun getRecordsForHive(hiveId: Int): Flow<List<HoneyRecord>>

    @Query("SELECT SUM(amountKg) FROM honey_records WHERE hiveId = :hiveId")
    suspend fun getTotalHoneyForHive(hiveId: Int): Double?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRecord(record: HoneyRecord): Long

    @Delete
    suspend fun deleteRecord(record: HoneyRecord)

    @Query("DELETE FROM honey_records WHERE hiveId = :hiveId")
    suspend fun deleteAllForHive(hiveId: Int)
}
