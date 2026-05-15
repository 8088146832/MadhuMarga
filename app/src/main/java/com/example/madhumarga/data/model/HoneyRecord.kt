package com.example.madhumarga.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "honey_records")
data class HoneyRecord(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val hiveId: Int,
    val amountKg: Double,
    val recordedAt: Long = System.currentTimeMillis(),
    val note: String = ""
)
