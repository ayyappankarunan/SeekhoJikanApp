package com.seekho.jikan.domain.repository

import com.seekho.jikan.domain.common.Resource
import com.seekho.jikan.domain.entity.Anime
import kotlinx.coroutines.flow.Flow

interface AnimeRepository {
    
    fun getTopAnime(forceRefresh: Boolean = false): Flow<Resource<List<Anime>>>
    
    fun getAnimeDetails(animeId: Int, forceRefresh: Boolean = false): Flow<Resource<Anime>>
    
    fun searchAnime(query: String): Flow<Resource<List<Anime>>>
}