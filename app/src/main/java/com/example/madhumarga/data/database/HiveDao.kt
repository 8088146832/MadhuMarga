package com.example.madhumarga.data.database

import androidx.room.*
import com.example.madhumarga.data.model.Hive
import kotlinx.coroutines.flow.Flow

@Dao
interface HiveDao {

    @Query("SELECT * FROM hives ORDER BY createdAt DESC")
    fun getAllHives(): Flow<List<Hive>>

    @Query("SELECT * FROM hives WHERE id = :hiveId")
    suspend fun getHiveById(hiveId: Int): Hive?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHive(hive: Hive): Long

    @Update
    suspend fun updateHive(hive: Hive)

    @Delete
    suspend fun deleteHive(hive: Hive)

    @Query("DELETE FROM hives WHERE id = :hiveId")
    suspend fun deleteHiveById(hiveId: Int)
}
