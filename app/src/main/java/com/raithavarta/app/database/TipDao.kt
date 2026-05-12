package com.raithavarta.app.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface TipDao {
    @Query("SELECT * FROM tips WHERE isSaved = 1 ORDER BY viewedAt DESC")
    fun savedTips(): Flow<List<TipEntity>>

    @Query("SELECT * FROM tips WHERE isLiked = 1 ORDER BY viewedAt DESC")
    fun favoriteTips(): Flow<List<TipEntity>>

    @Query("SELECT * FROM tips ORDER BY viewedAt DESC LIMIT 20")
    fun recentlyViewedTips(): Flow<List<TipEntity>>

    @Query("SELECT * FROM tips")
    suspend fun allStoredTips(): List<TipEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertTip(tip: TipEntity)

    @Query("UPDATE tips SET isSaved = :saved, viewedAt = :timestamp WHERE id = :tipId")
    suspend fun setSaved(tipId: Int, saved: Boolean, timestamp: Long)

    @Query("UPDATE tips SET isLiked = :liked, viewedAt = :timestamp WHERE id = :tipId")
    suspend fun setLiked(tipId: Int, liked: Boolean, timestamp: Long)
}
