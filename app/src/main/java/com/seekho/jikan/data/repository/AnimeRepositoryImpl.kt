package com.seekho.jikan.data.repository

import com.seekho.jikan.data.local.datasource.AnimeLocalDataSource
import com.seekho.jikan.data.mapper.AnimeMapper
import com.seekho.jikan.data.remote.datasource.AnimeRemoteDataSource
import com.seekho.jikan.domain.common.NetworkResult
import com.seekho.jikan.domain.common.Resource
import com.seekho.jikan.domain.entity.Anime
import com.seekho.jikan.domain.repository.AnimeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AnimeRepositoryImpl @Inject constructor(
    private val remoteDataSource: AnimeRemoteDataSource,
    private val localDataSource: AnimeLocalDataSource,
    private val mapper: AnimeMapper
) : AnimeRepository {
    
    override fun getTopAnime(forceRefresh: Boolean): Flow<Resource<List<Anime>>> = flow {
        emit(Resource.Loading)
        
        try {
            // Check if we should fetch from cache
            if (!forceRefresh && localDataSource.isDataFresh()) {
                localDataSource.getAllAnime().collect { animeEntities ->
                    if (animeEntities.isNotEmpty()) {
                        val animeList = mapper.entityListToDomainList(animeEntities)
                        emit(Resource.Success(animeList))
                        return@collect
                    }
                }
            }
            
            // Fetch from network
            when (val networkResult = remoteDataSource.getTopAnime()) {
                is NetworkResult.Success -> {
                    val domainList = mapper.dtoListToDomainList(networkResult.data)
                    val entityList = mapper.domainListToEntityList(domainList)
                    
                    // Cache the data
                    localDataSource.insertAllAnime(entityList)
                    
                    emit(Resource.Success(domainList))
                }
                is NetworkResult.Error -> {
                    // Try to load from cache as fallback
                    localDataSource.getAllAnime().collect { animeEntities ->
                        if (animeEntities.isNotEmpty()) {
                            val animeList = mapper.entityListToDomainList(animeEntities)
                            emit(Resource.Success(animeList))
                        } else {
                            emit(Resource.Error(networkResult.message))
                        }
                    }
                }
                NetworkResult.Loading -> {
                    emit(Resource.Loading)
                }
            }
            
        } catch (e: Exception) {
            // Fallback to local data
            localDataSource.getAllAnime().collect { animeEntities ->
                if (animeEntities.isNotEmpty()) {
                    val animeList = mapper.entityListToDomainList(animeEntities)
                    emit(Resource.Success(animeList))
                } else {
                    emit(Resource.Error("Failed to load anime: ${e.message}"))
                }
            }
        }
    }
    
    override fun getAnimeDetails(animeId: Int, forceRefresh: Boolean): Flow<Resource<Anime>> = flow {
        emit(Resource.Loading)
        
        try {
            // Check cache first unless force refresh
            if (!forceRefresh) {
                localDataSource.getAnimeById(animeId)?.let { animeEntity ->
                    val anime = mapper.entityToDomain(animeEntity)
                    emit(Resource.Success(anime))
                    
                    // Check if data is fresh, if so, don't fetch from network
                    val maxAge = System.currentTimeMillis() - (24 * 60 * 60 * 1000) // 24 hours
                    if (animeEntity.lastUpdated > maxAge) {
                        return@flow
                    }
                }
            }
            
            // Fetch from network
            when (val networkResult = remoteDataSource.getAnimeDetails(animeId)) {
                is NetworkResult.Success -> {
                    val domainAnime = mapper.dtoToDomain(networkResult.data)
                    val animeEntity = mapper.domainToEntity(domainAnime)
                    
                    // Cache the data
                    localDataSource.insertAnime(animeEntity)
                    
                    emit(Resource.Success(domainAnime))
                }
                is NetworkResult.Error -> {
                    // Try to load from cache as fallback
                    localDataSource.getAnimeById(animeId)?.let { animeEntity ->
                        val anime = mapper.entityToDomain(animeEntity)
                        emit(Resource.Success(anime))
                    } ?: emit(Resource.Error(networkResult.message))
                }
                NetworkResult.Loading -> {
                    emit(Resource.Loading)
                }
            }
            
        } catch (e: Exception) {
            // Fallback to local data
            localDataSource.getAnimeById(animeId)?.let { animeEntity ->
                val anime = mapper.entityToDomain(animeEntity)
                emit(Resource.Success(anime))
            } ?: emit(Resource.Error("Failed to load anime details: ${e.message}"))
        }
    }
    
    override fun searchAnime(query: String): Flow<Resource<List<Anime>>> = flow {
        emit(Resource.Loading)
        
        try {
            // First, search in local database
            localDataSource.searchAnime(query).collect { animeEntities ->
                if (animeEntities.isNotEmpty()) {
                    val animeList = mapper.entityListToDomainList(animeEntities)
                    emit(Resource.Success(animeList))
                }
            }
            
            // Then search from network for fresh results
            when (val networkResult = remoteDataSource.searchAnime(query)) {
                is NetworkResult.Success -> {
                    val domainList = mapper.dtoListToDomainList(networkResult.data)
                    val entityList = mapper.domainListToEntityList(domainList)
                    
                    // Cache the search results
                    localDataSource.insertAllAnime(entityList)
                    
                    emit(Resource.Success(domainList))
                }
                is NetworkResult.Error -> {
                    // Already emitted local results if available
                    localDataSource.searchAnime(query).collect { animeEntities ->
                        if (animeEntities.isEmpty()) {
                            emit(Resource.Error(networkResult.message))
                        }
                    }
                }
                NetworkResult.Loading -> {
                    // Already emitted loading
                }
            }
            
        } catch (e: Exception) {
            emit(Resource.Error("Search failed: ${e.message}"))
        }
    }
    
}