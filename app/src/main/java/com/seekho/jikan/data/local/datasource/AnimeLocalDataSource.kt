package com.seekho.jikan.data.local.datasource

import com.seekho.jikan.data.local.dao.AnimeDao
import com.seekho.jikan.data.local.entity.AnimeEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AnimeLocalDataSource @Inject constructor(
    private val animeDao: AnimeDao
) {
    
    fun getAllAnime(): Flow<List<AnimeEntity>> {
        return animeDao.getAllAnime()
    }
    
    suspend fun getAnimeById(animeId: Int): AnimeEntity? {
        return animeDao.getAnimeById(animeId)
    }
    
    fun searchAnime(query: String): Flow<List<AnimeEntity>> {
        return animeDao.searchAnime(query)
    }
    
    suspend fun insertAnime(anime: AnimeEntity) {
        animeDao.insertAnime(anime)
    }
    
    suspend fun insertAllAnime(animeList: List<AnimeEntity>) {
        animeDao.insertAllAnime(animeList)
    }
    
    suspend fun deleteAllAnime() {
        animeDao.deleteAllAnime()
    }
    
    suspend fun isDataFresh(maxAgeHours: Int = 24): Boolean {
        val maxAge = System.currentTimeMillis() - (maxAgeHours * 60 * 60 * 1000)
        val totalCount = animeDao.getAnimeCount()
        val staleCount = animeDao.getStaleAnime(maxAge).size
        
        return if (totalCount == 0) false
        else (staleCount.toFloat() / totalCount) < 0.5 // Less than 50% stale data
    }
}