package com.example.madhumarga.data.repository

import com.example.madhumarga.data.database.HiveDao
import com.example.madhumarga.data.database.HoneyRecordDao
import com.example.madhumarga.data.model.Hive
import com.example.madhumarga.data.model.HoneyRecord
import kotlinx.coroutines.flow.Flow

class HiveRepository(
    private val hiveDao: HiveDao,
    private val honeyRecordDao: HoneyRecordDao
) {
    val allHives: Flow<List<Hive>> = hiveDao.getAllHives()

    suspend fun getHiveById(id: Int): Hive? = hiveDao.getHiveById(id)

    suspend fun insertHive(hive: Hive): Long = hiveDao.insertHive(hive)

    suspend fun updateHive(hive: Hive) = hiveDao.updateHive(hive)

    suspend fun deleteHive(hive: Hive) {
        honeyRecordDao.deleteAllForHive(hive.id)
        hiveDao.deleteHive(hive)
    }

    fun getHoneyRecords(hiveId: Int): Flow<List<HoneyRecord>> =
        honeyRecordDao.getRecordsForHive(hiveId)

    suspend fun getTotalHoney(hiveId: Int): Double =
        honeyRecordDao.getTotalHoneyForHive(hiveId) ?: 0.0

    suspend fun addHoneyRecord(record: HoneyRecord): Long =
        honeyRecordDao.insertRecord(record)

    suspend fun deleteHoneyRecord(record: HoneyRecord) =
        honeyRecordDao.deleteRecord(record)
}
