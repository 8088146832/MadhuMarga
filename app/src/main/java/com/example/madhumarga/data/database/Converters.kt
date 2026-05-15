package com.example.madhumarga.data.database

import androidx.room.TypeConverter
import com.example.madhumarga.data.model.ActivityLevel

class Converters {
    @TypeConverter
    fun fromActivityLevel(level: ActivityLevel): String = level.name

    @TypeConverter
    fun toActivityLevel(value: String): ActivityLevel = ActivityLevel.valueOf(value)
}
