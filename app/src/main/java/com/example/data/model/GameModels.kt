package com.example.data.model

enum class GameMode(val title: String, val subtitle: String, val iconEmoji: String) {
    QUIZ_GENERAL("Quiz Côte d'Ivoire", "Toutes catégories & 5 000+ questions", "🧠"),
    DEFI_CHRONO("Défi Chrono", "60 secondes pour battre ton record", "⏱️"),
    DEVINE_REGION("Devine la Région / Photo", "Reconnais les paysages et lieux", "🖼️"),
    VRAI_FAUX("Vrai ou Faux", "Réponds vite et apprends les faits", "✔️"),
    CARTE_MYSTERE("Carte Mystère", "Localise les régions sur la carte", "🧩"),
    PERSONNALITE_MYSTERE("Personnalité Mystère", "Devine grâce aux indices progressifs", "👤"),
    MONUMENT_MYSTERE("Monument Mystère", "Reconnais les trésors d'architecture", "🏛️"),
    CULTURE_CHALLENGE("Culture & Traditions", "Masques, danses, peuples & cuisine", "🎭"),
    DEFI_QUOTIDIEN("Défi du Jour", "20 questions du jour + Bonus 2x XP", "📅"),
    MODE_EXPERT("Mode Expert", "Reservé aux véritables Légendes", "👑"),
    AI_GENERATED("Quiz IA Gnanhi", "Génère un quiz sur n'importe quel thème", "⚡")
}

data class QuizQuestion(
    val id: String,
    val category: String, // e.g. "Histoire", "Géographie", "Régions", "Districts", "Villes", "Communes", "Personnalités", "Présidents", "Culture", "Traditions", "Gastronomie", "Faune & Flore", "Monuments", "Tourisme", "Économie", "Sport", "Musique", "Cinéma", "Politique", "Langues", "Éducation"
    val questionText: String,
    val options: List<String>,
    val correctOptionIndex: Int,
    val explanation: String,
    val difficulty: String = "Moyen", // "Facile", "Moyen", "Difficile", "Expert"
    val imageRes: Int? = null,
    val mapRegionName: String = "",
    val progressiveClues: List<String> = emptyList()
)

data class PlayerProfile(
    val level: Int = 1,
    val levelTitle: String = "Débutant",
    val currentXp: Int = 120,
    val nextLevelXp: Int = 300,
    val coins: Int = 250,
    val dailyStreak: Int = 3,
    val quizzesCompleted: Int = 5,
    val totalQuestionsAnswered: Int = 42,
    val correctAnswers: Int = 36,
    val totalTimePlayedSeconds: Long = 840,
    val bestChronoScore: Int = 14,
    val soundEnabled: Boolean = true
)

data class BadgeItem(
    val id: String,
    val title: String,
    val description: String,
    val iconEmoji: String,
    val isUnlocked: Boolean = false,
    val requiredCount: Int = 1,
    val currentProgress: Int = 0
)

data class LeaderboardEntry(
    val rank: Int,
    val playerName: String,
    val regionName: String,
    val xp: Int,
    val levelTitle: String,
    val badgesCount: Int,
    val avatarEmoji: String,
    val isUser: Boolean = false
)

data class QuizSessionState(
    val gameMode: GameMode,
    val questions: List<QuizQuestion> = emptyList(),
    val currentQuestionIndex: Int = 0,
    val selectedOptionIndex: Int? = null,
    val isAnswerConfirmed: Boolean = false,
    val score: Int = 0,
    val comboStreak: Int = 0,
    val timeRemainingSeconds: Int = 60,
    val isCompleted: Boolean = false,
    val xpEarned: Int = 0,
    val coinsEarned: Int = 0,
    val newBadgesUnlocked: List<BadgeItem> = emptyList(),
    val cluesRevealedCount: Int = 1
)
