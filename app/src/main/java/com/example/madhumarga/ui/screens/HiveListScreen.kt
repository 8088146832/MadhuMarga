package com.example.madhumarga.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.madhumarga.data.model.Hive
import com.example.madhumarga.ui.components.ActivityBadge
import com.example.madhumarga.ui.components.StatCard
import com.example.madhumarga.viewmodel.HiveViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HiveListScreen(
    viewModel: HiveViewModel,
    onAddHive: () -> Unit,
    onHiveClick: (Int) -> Unit
) {
    val hives by viewModel.allHives.collectAsState()
    var hiveToDelete by remember { mutableStateOf<Hive?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("🐝 MadhuMarga", fontWeight = FontWeight.Bold)
                        Text("Beehive Manager", fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f))
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddHive,
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Hive")
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Summary stats
            if (hives.isNotEmpty()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatCard(
                        label = "Total Hives",
                        value = "${hives.size}",
                        modifier = Modifier.weight(1f)
                    )
                    StatCard(
                        label = "Total Honey (kg)",
                        value = String.format("%.1f", hives.sumOf { it.honeyKg }),
                        modifier = Modifier.weight(1f)
                    )
                    StatCard(
                        label = "Active Hives",
                        value = "${hives.count { it.queenPresent }}",
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            if (hives.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("🍯", fontSize = 64.sp)
                        Spacer(Modifier.height(16.dp))
                        Text(
                            "No hives yet!",
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                        Text(
                            "Tap + to register your first hive",
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                        )
                    }
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(hives, key = { it.id }) { hive ->
                        HiveCard(
                            hive = hive,
                            onClick = { onHiveClick(hive.id) },
                            onDelete = { hiveToDelete = hive }
                        )
                    }
                }
            }
        }
    }

    // Delete confirmation dialog
    hiveToDelete?.let { hive ->
        AlertDialog(
            onDismissRequest = { hiveToDelete = null },
            title = { Text("Delete Hive") },
            text = { Text("Are you sure you want to delete \"${hive.name}\"? This will also delete all honey records.") },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.deleteHive(hive)
                    hiveToDelete = null
                }) { Text("Delete", color = MaterialTheme.colorScheme.error) }
            },
            dismissButton = {
                TextButton(onClick = { hiveToDelete = null }) { Text("Cancel") }
            }
        )
    }
}

@Composable
private fun HiveCard(hive: Hive, onClick: () -> Unit, onDelete: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("🏠", fontSize = 32.sp)
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(hive.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(
                    "📍 ${hive.location}",
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
                Spacer(Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ActivityBadge(hive.activityLevel)
                    if (!hive.queenPresent) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.error.copy(alpha = 0.15f)
                        ) {
                            Text(
                                "No Queen",
                                color = MaterialTheme.colorScheme.error,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                }
                if (hive.honeyKg > 0) {
                    Spacer(Modifier.height(4.dp))
                    Text(
                        "🍯 ${String.format("%.1f", hive.honeyKg)} kg collected",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
            IconButton(onClick = onDelete) {
                Icon(
                    Icons.Default.Delete,
                    contentDescription = "Delete",
                    tint = MaterialTheme.colorScheme.error.copy(alpha = 0.6f)
                )
            }
        }
    }
}
