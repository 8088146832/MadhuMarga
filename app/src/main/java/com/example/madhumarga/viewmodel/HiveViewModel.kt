package com.example.madhumarga.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.madhumarga.data.database.AppDatabase
import com.example.madhumarga.data.model.ActivityLevel
import com.example.madhumarga.data.model.Hive
import com.example.madhumarga.data.model.HoneyRecord
import com.example.madhumarga.data.repository.HiveRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class HiveViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: HiveRepository

    val allHives: StateFlow<List<Hive>>

    init {
        val db = AppDatabase.getDatabase(application)
        repository = HiveRepository(db.hiveDao(), db.honeyRecordDao())
        allHives = repository.allHives
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    }

    fun addHive(
        name: String,
        location: String,
        queenPresent: Boolean,
        activityLevel: ActivityLevel,
        notes: String
    ) = viewModelScope.launch {
        val hive = Hive(
            name = name.trim(),
            location = location.trim(),
            queenPresent = queenPresent,
            activityLevel = activityLevel,
            notes = notes.trim()
        )
        repository.insertHive(hive)
    }

    fun updateHive(hive: Hive) = viewModelScope.launch {
        repository.updateHive(hive)
    }

    fun deleteHive(hive: Hive) = viewModelScope.launch {
        repository.deleteHive(hive)
    }

    fun getHoneyRecords(hiveId: Int): Flow<List<HoneyRecord>> =
        repository.getHoneyRecords(hiveId)

    fun addHoneyRecord(hiveId: Int, amountKg: Double, note: String) = viewModelScope.launch {
        val record = HoneyRecord(hiveId = hiveId, amountKg = amountKg, note = note)
        repository.addHoneyRecord(record)
        // Also update hive's total
        val hive = repository.getHiveById(hiveId)
        hive?.let {
            val total = repository.getTotalHoney(hiveId)
            repository.updateHive(it.copy(honeyKg = total))
        }
    }

    fun deleteHoneyRecord(record: HoneyRecord) = viewModelScope.launch {
        repository.deleteHoneyRecord(record)
        val hive = repository.getHiveById(record.hiveId)
        hive?.let {
            val total = repository.getTotalHoney(record.hiveId)
            repository.updateHive(it.copy(honeyKg = total))
        }
    }
}
