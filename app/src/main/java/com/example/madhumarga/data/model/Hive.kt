package com.example.madhumarga.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "hives")
data class Hive(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val location: String,
    val queenPresent: Boolean = true,
    val honeyKg: Double = 0.0,
    val activityLevel: ActivityLevel = ActivityLevel.MEDIUM,
    val notes: String = "",
    val createdAt: Long = System.currentTimeMillis()
)

enum class ActivityLevel(val label: String) {
    LOW("Low"),
    MEDIUM("Medium"),
    HIGH("High")
}
