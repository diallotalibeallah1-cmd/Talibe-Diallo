package com.example.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ArticleDao {
    @Query("SELECT * FROM saved_articles ORDER BY savedAt DESC")
    fun getAllSavedArticles(): Flow<List<SavedArticle>>

    @Query("SELECT EXISTS(SELECT 1 FROM saved_articles WHERE id = :id)")
    fun isArticleSaved(id: String): Flow<Boolean>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertArticle(article: SavedArticle)

    @Query("DELETE FROM saved_articles WHERE id = :id")
    suspend fun deleteArticleById(id: String)
}

@Dao
interface RadioDao {
    @Query("SELECT * FROM favorite_radios")
    fun getFavoriteRadios(): Flow<List<FavoriteRadio>>

    @Query("SELECT EXISTS(SELECT 1 FROM favorite_radios WHERE id = :id)")
    fun isRadioFavorite(id: String): Flow<Boolean>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavoriteRadio(radio: FavoriteRadio)

    @Query("DELETE FROM favorite_radios WHERE id = :id")
    suspend fun deleteFavoriteRadioById(id: String)
}
