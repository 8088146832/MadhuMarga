package com.example.madhumarga.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.madhumarga.data.model.Hive
import com.example.madhumarga.data.model.HoneyRecord

@Database(
    entities = [Hive::class, HoneyRecord::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {

    abstract fun hiveDao(): HiveDao
    abstract fun honeyRecordDao(): HoneyRecordDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "madhumarga_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
