package com.example.madhumarga.utils

import com.example.madhumarga.data.model.ActivityLevel
import com.example.madhumarga.data.model.Hive

data class Suggestion(
    val emoji: String,
    val title: String,
    val description: String,
    val priority: SuggestionPriority = SuggestionPriority.INFO
)

enum class SuggestionPriority { HIGH, MEDIUM, INFO }

object SuggestionEngine {

    private const val HONEY_HARVEST_THRESHOLD_KG = 20.0

    fun getSuggestions(hive: Hive): List<Suggestion> {
        val suggestions = mutableListOf<Suggestion>()

        if (!hive.queenPresent) {
            suggestions.add(
                Suggestion(
                    emoji = "👑",
                    title = "Queen Bee Missing",
                    description = "No queen detected in ${hive.name}. Add a new queen as soon as possible to prevent colony collapse.",
                    priority = SuggestionPriority.HIGH
                )
            )
        }

        if (hive.activityLevel == ActivityLevel.LOW) {
            suggestions.add(
                Suggestion(
                    emoji = "⚠️",
                    title = "Low Activity Alert",
                    description = "${hive.name} is showing low activity. Inspect for disease, pests, or lack of food supply.",
                    priority = SuggestionPriority.MEDIUM
                )
            )
        }

        if (hive.honeyKg >= HONEY_HARVEST_THRESHOLD_KG) {
            suggestions.add(
                Suggestion(
                    emoji = "🍯",
                    title = "Ready for Harvest",
                    description = "${hive.name} has ${hive.honeyKg} kg of honey — it's time to harvest!",
                    priority = SuggestionPriority.INFO
                )
            )
        }

        if (hive.activityLevel == ActivityLevel.HIGH && hive.queenPresent) {
            suggestions.add(
                Suggestion(
                    emoji = "🐝",
                    title = "Hive is Thriving",
                    description = "${hive.name} is healthy and active. Consider adding a super to give bees more room.",
                    priority = SuggestionPriority.INFO
                )
            )
        }

        if (suggestions.isEmpty()) {
            suggestions.add(
                Suggestion(
                    emoji = "✅",
                    title = "All Good",
                    description = "${hive.name} appears healthy. Keep monitoring regularly.",
                    priority = SuggestionPriority.INFO
                )
            )
        }

        return suggestions.sortedBy { it.priority.ordinal }
    }
}
