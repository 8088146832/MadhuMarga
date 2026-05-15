package com.example.madhumarga.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.madhumarga.data.model.HoneyRecord
import com.example.madhumarga.ui.components.ActivityBadge
import com.example.madhumarga.ui.components.SuggestionCard
import com.example.madhumarga.utils.DateUtils
import com.example.madhumarga.utils.SuggestionEngine
import com.example.madhumarga.viewmodel.HiveViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HiveDetailScreen(
    hiveId: Int,
    viewModel: HiveViewModel,
    onBack: () -> Unit
) {
    val hives by viewModel.allHives.collectAsState()
    val hive = hives.firstOrNull { it.id == hiveId }
    val honeyRecords by viewModel.getHoneyRecords(hiveId).collectAsState(initial = emptyList())

    var showAddHoney by remember { mutableStateOf(false) }
    var honeyAmount by remember { mutableStateOf("") }
    var honeyNote by remember { mutableStateOf("") }

    if (hive == null) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    val suggestions = remember(hive) { SuggestionEngine.getSuggestions(hive) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(hive.name, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { /* future: edit */ }) {
                        Icon(Icons.Default.Star, contentDescription = "Favourite",
                            tint = MaterialTheme.colorScheme.onPrimary)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { showAddHoney = true },
                containerColor = MaterialTheme.colorScheme.primary,
                icon = { Text("🍯") },
                text = { Text("Log Honey") }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(bottom = 80.dp)
        ) {
            // Hive info card
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("🏠", fontSize = 36.sp)
                            Spacer(Modifier.width(12.dp))
                            Column {
                                Text(hive.name, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                                Text("📍 ${hive.location.ifBlank { "Location not set" }}",
                                    fontSize = 13.sp,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                            }
                        }
                        Spacer(Modifier.height(12.dp))
                        Divider()
                        Spacer(Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            InfoItem(label = "Activity", value = { ActivityBadge(hive.activityLevel) })
                            InfoItem(label = "Queen", value = {
                                Text(
                                    if (hive.queenPresent) "👑 Present" else "❌ Missing",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (hive.queenPresent) MaterialTheme.colorScheme.primary
                                    else MaterialTheme.colorScheme.error
                                )
                            })
                            InfoItem(label = "Honey (kg)", value = {
                                Text(
                                    "🍯 ${String.format("%.1f", hive.honeyKg)}",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            })
                        }
                        if (hive.notes.isNotBlank()) {
                            Spacer(Modifier.height(12.dp))
                            Divider()
                            Spacer(Modifier.height(8.dp))
                            Text("📝 Notes", fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                            Text(hive.notes, fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
                        }
                        Text(
                            "Added ${DateUtils.formatDate(hive.createdAt)}",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                            modifier = Modifier.padding(top = 8.dp)
                        )
                    }
                }
            }

            // Suggestions
            item {
                Text(
                    "💡 Smart Suggestions",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }
            items(suggestions) { suggestion ->
                SuggestionCard(suggestion)
            }

            // Honey records
            item {
                Text(
                    "🍯 Honey Records",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 8.dp)
                )
            }
            if (honeyRecords.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("No honey records yet. Tap the button to log a harvest.",
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                            fontSize = 13.sp)
                    }
                }
            } else {
                items(honeyRecords, key = { it.id }) { record ->
                    HoneyRecordItem(record, onDelete = { viewModel.deleteHoneyRecord(record) })
                }
            }
        }
    }

    // Add honey dialog
    if (showAddHoney) {
        AlertDialog(
            onDismissRequest = { showAddHoney = false; honeyAmount = ""; honeyNote = "" },
            title = { Text("Log Honey Harvest") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(
                        value = honeyAmount,
                        onValueChange = { honeyAmount = it },
                        label = { Text("Amount (kg)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = honeyNote,
                        onValueChange = { honeyNote = it },
                        label = { Text("Note (optional)") },
                        singleLine = true
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    val amount = honeyAmount.toDoubleOrNull()
                    if (amount != null && amount > 0) {
                        viewModel.addHoneyRecord(hiveId, amount, honeyNote)
                        showAddHoney = false
                        honeyAmount = ""
                        honeyNote = ""
                    }
                }) { Text("Add") }
            },
            dismissButton = {
                TextButton(onClick = { showAddHoney = false; honeyAmount = "" }) { Text("Cancel") }
            }
        )
    }
}

@Composable
private fun InfoItem(label: String, value: @Composable () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(label, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
        Spacer(Modifier.height(4.dp))
        value()
    }
}

@Composable
private fun HoneyRecordItem(record: HoneyRecord, onDelete: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("🍯", fontSize = 24.sp)
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text("${String.format("%.2f", record.amountKg)} kg", fontWeight = FontWeight.SemiBold)
                Text(DateUtils.formatDateTime(record.recordedAt),
                    fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
                if (record.note.isNotBlank()) {
                    Text(record.note, fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                }
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = "Delete",
                    tint = MaterialTheme.colorScheme.error.copy(alpha = 0.5f),
                    modifier = Modifier.size(18.dp))
            }
        }
    }
}
