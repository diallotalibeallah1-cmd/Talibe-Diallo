package com.example.data.model

import java.text.Normalizer
import java.util.Locale

enum class SearchResultType(val label: String, val emoji: String) {
    NEWS("Actualité", "📰"),
    REGION("Région", "🗺️"),
    CITY("Ville", "🏙️"),
    TOURISM("Lieu Touristique", "🏖️"),
    HISTORY("Histoire", "📜"),
    PERSONALITY("Personnalité", "👑"),
    QUIZ("Quiz & Défi", "🎮")
}

data class GlobalSearchResultItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val categoryBadge: String,
    val type: SearchResultType,
    val targetTab: Int,
    val rawTextForMatching: String = "",
    val extraData: String? = null
)

object SearchUtils {
    fun normalize(input: String): String {
        if (input.isBlank()) return ""
        val temp = Normalizer.normalize(input, Normalizer.Form.NFD)
        val regex = "\\p{InCombiningDiacriticalMarks}+".toRegex()
        return regex.replace(temp, "")
            .lowercase(Locale.ROOT)
            .replace("-", " ")
            .replace("'", " ")
            .replace("'", " ")
            .replace(",", " ")
            .replace(".", " ")
            .trim()
    }

    fun isMatch(queryNormalized: String, itemNormalizedText: String): Boolean {
        if (queryNormalized.isBlank()) return false
        if (itemNormalizedText.contains(queryNormalized)) return true
        
        val queryTokens = queryNormalized.split("\\s+".toRegex()).filter { it.length >= 2 }
        if (queryTokens.isEmpty()) return false
        
        var matches = 0
        for (token in queryTokens) {
            if (itemNormalizedText.contains(token)) {
                matches++
            }
        }
        return matches > 0
    }
}
