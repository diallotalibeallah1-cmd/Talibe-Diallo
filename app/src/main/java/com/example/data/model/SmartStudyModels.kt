package com.example.data.model

import androidx.compose.ui.graphics.vector.ImageVector

data class AcademicLevel(
    val id: String,
    val name: String,
    val category: String, // "Primaire", "Collège", "Lycée", "Supérieur & Concours"
    val examName: String? = null, // e.g. "CEPE", "BEPC", "BAC D"
    val description: String,
    val subjectsCount: Int
)

data class SubjectItem(
    val id: String,
    val name: String,
    val iconEmoji: String,
    val coefficient: Int,
    val description: String,
    val modulesCount: Int,
    val colorHex: String
)

data class ExamPaper(
    val id: String,
    val title: String, // e.g. "BAC D 2024 - Mathématiques"
    val examType: String, // "BAC D", "BEPC", "CEPE", "BAC A"
    val year: Int,
    val subject: String,
    val durationMinutes: Int,
    val coefficient: Int,
    val difficulty: String, // "Facile", "Moyen", "Difficile"
    val pdfUrl: String? = null,
    val questions: List<String>,
    val correctionSteps: List<String>,
    val methodologyTips: String
)

data class CourseModule(
    val id: String,
    val title: String,
    val subject: String,
    val level: String,
    val summary: String,
    val keyConcepts: List<String>,
    val flashcards: List<FlashcardItem>,
    val quizQuestions: List<QuizQuestionItem>
)

data class FlashcardItem(
    val id: String,
    val question: String,
    val answer: String,
    val subject: String
)

data class QuizQuestionItem(
    val id: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class HomeworkScanResult(
    val id: String,
    val subject: String,
    val grade: Int, // e.g. 15 out of 20
    val maxGrade: Int = 20,
    val title: String,
    val originalText: String,
    val errorAnalysis: List<String>,
    val stepByStepCorrection: List<String>,
    val reinforcementExercise: String
)

data class StudyPlannerEvent(
    val id: String,
    val subject: String,
    val topic: String,
    val date: String,
    val timeSlot: String,
    val durationMinutes: Int,
    val isCompleted: Boolean = false
)

data class UserStudyProfile(
    val name: String = "Talibe Diallo",
    val level: String = "Terminale D",
    val schoolName: String = "Lycée Classique d'Abidjan",
    val targetExam: String = "BAC D 2026",
    val xpPoints: Int = 1850,
    val levelRank: String = "Major de Promotion",
    val streakDays: Int = 12,
    val totalStudyHours: Float = 34.5f,
    val completedQuizzesCount: Int = 28,
    val averageGrade: Float = 15.8f,
    val isPremium: Boolean = false
)

data class StudyBadgeItem(
    val id: String,
    val title: String,
    val description: String,
    val emoji: String,
    val isUnlocked: Boolean
)

data class LeaderboardStudent(
    val rank: Int,
    val name: String,
    val school: String,
    val level: String,
    val xp: Int,
    val isCurrentUser: Boolean = false
)

data class SubscriptionPlan(
    val id: String,
    val title: String,
    val priceFcfa: String,
    val duration: String,
    val description: String,
    val features: List<String>,
    val isPopular: Boolean = false
)
