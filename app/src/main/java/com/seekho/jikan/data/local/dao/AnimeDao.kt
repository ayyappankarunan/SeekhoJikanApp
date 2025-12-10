package com.seekho.jikan.data.local.dao

import androidx.room.*
import com.seekho.jikan.data.local.entity.AnimeEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AnimeDao {
    
    @Query("SELECT * FROM anime ORDER BY rank ASC")
    fun getAllAnime(): Flow<List<AnimeEntity>>
    
    @Query("SELECT * FROM anime WHERE malId = :animeId")
    suspend fun getAnimeById(animeId: Int): AnimeEntity?
    
    @Query("SELECT * FROM anime WHERE title LIKE '%' || :query || '%' OR titleEnglish LIKE '%' || :query || '%'")
    fun searchAnime(query: String): Flow<List<AnimeEntity>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAnime(anime: AnimeEntity)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllAnime(animeList: List<AnimeEntity>)
    
    @Query("DELETE FROM anime")
    suspend fun deleteAllAnime()
    
    @Query("SELECT COUNT(*) FROM anime")
    suspend fun getAnimeCount(): Int
    
    @Query("SELECT * FROM anime WHERE lastUpdated < :timestamp")
    suspend fun getStaleAnime(timestamp: Long): List<AnimeEntity>
}