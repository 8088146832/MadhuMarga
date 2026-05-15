package com.example.madhumarga.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.madhumarga.data.model.ActivityLevel
import com.example.madhumarga.ui.theme.ErrorRed
import com.example.madhumarga.ui.theme.SuccessGreen
import com.example.madhumarga.ui.theme.WarningOrange
import com.example.madhumarga.utils.Suggestion
import com.example.madhumarga.utils.SuggestionPriority

@Composable
fun ActivityBadge(level: ActivityLevel) {
    val (color, label) = when (level) {
        ActivityLevel.HIGH -> Pair(SuccessGreen, "High")
        ActivityLevel.MEDIUM -> Pair(Color(0xFFF59E0B), "Medium")
        ActivityLevel.LOW -> Pair(ErrorRed, "Low")
    }
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = color.copy(alpha = 0.15f)
    ) {
        Text(
            text = label,
            color = color,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
        )
    }
}

@Composable
fun SuggestionCard(suggestion: Suggestion) {
    val borderColor = when (suggestion.priority) {
        SuggestionPriority.HIGH -> ErrorRed
        SuggestionPriority.MEDIUM -> WarningOrange
        SuggestionPriority.INFO -> SuccessGreen
    }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .size(4.dp, 48.dp)
                    .background(borderColor, RoundedCornerShape(2.dp))
            )
            Spacer(Modifier.width(12.dp))
            Column {
                Text(
                    text = "${suggestion.emoji}  ${suggestion.title}",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = suggestion.description,
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
            }
        }
    }
}

@Composable
fun StatCard(label: String, value: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = value, fontWeight = FontWeight.Bold, fontSize = 20.sp)
            Text(text = label, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
        }
    }
}
