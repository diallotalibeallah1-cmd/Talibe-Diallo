package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "saved_articles")
data class SavedArticle(
    @PrimaryKey val id: String,
    val title: String,
    val category: String,
    val summary: String,
    val content: String,
    val source: String,
    val timeAgo: String,
    val imageUrl: String,
    val savedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "favorite_radios")
data class FavoriteRadio(
    @PrimaryKey val id: String,
    val name: String,
    val frequency: String,
    val streamUrl: String,
    val genre: String
)
