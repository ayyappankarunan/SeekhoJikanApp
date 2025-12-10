package com.seekho.jikan.data.mapper

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.seekho.jikan.data.local.entity.AnimeEntity
import com.seekho.jikan.data.remote.dto.AnimeDto
import com.seekho.jikan.domain.entity.Anime
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AnimeMapper @Inject constructor() {
    
    private val gson = Gson()
    
    fun dtoToDomain(dto: AnimeDto): Anime {
        return Anime(
            malId = dto.malId,
            title = dto.title,
            titleEnglish = dto.titleEnglish,
            type = dto.type,
            episodes = dto.episodes,
            status = dto.status,
            duration = dto.duration,
            score = dto.score,
            scoredBy = dto.scoredBy,
            rank = dto.rank,
            synopsis = dto.synopsis,
            imageUrl = dto.images?.jpg?.imageUrl,
            largeImageUrl = dto.images?.jpg?.largeImageUrl,
            genres = dto.genres?.map { it.name } ?: emptyList(),
            studios = dto.studios?.map { it.name } ?: emptyList(),
            trailerUrl = dto.trailer?.embedUrl ?: dto.trailer?.url
        )
    }
    
    fun domainToEntity(domain: Anime): AnimeEntity {
        return AnimeEntity(
            malId = domain.malId,
            title = domain.title,
            titleEnglish = domain.titleEnglish,
            type = domain.type,
            episodes = domain.episodes,
            status = domain.status,
            duration = domain.duration,
            score = domain.score,
            scoredBy = domain.scoredBy,
            rank = domain.rank,
            synopsis = domain.synopsis,
            imageUrl = domain.imageUrl,
            largeImageUrl = domain.largeImageUrl,
            genres = gson.toJson(domain.genres),
            studios = gson.toJson(domain.studios),
            trailerUrl = domain.trailerUrl
        )
    }
    
    fun entityToDomain(entity: AnimeEntity): Anime {
        val genresList: List<String> = try {
            gson.fromJson(entity.genres, object : TypeToken<List<String>>() {}.type)
        } catch (e: Exception) {
            emptyList()
        }
        
        val studiosList: List<String> = try {
            gson.fromJson(entity.studios, object : TypeToken<List<String>>() {}.type)
        } catch (e: Exception) {
            emptyList()
        }
        
        return Anime(
            malId = entity.malId,
            title = entity.title,
            titleEnglish = entity.titleEnglish,
            type = entity.type,
            episodes = entity.episodes,
            status = entity.status,
            duration = entity.duration,
            score = entity.score,
            scoredBy = entity.scoredBy,
            rank = entity.rank,
            synopsis = entity.synopsis,
            imageUrl = entity.imageUrl,
            largeImageUrl = entity.largeImageUrl,
            genres = genresList,
            studios = studiosList,
            trailerUrl = entity.trailerUrl
        )
    }
    
    fun dtoListToDomainList(dtoList: List<AnimeDto>): List<Anime> {
        return dtoList.map { dtoToDomain(it) }
    }
    
    fun domainListToEntityList(domainList: List<Anime>): List<AnimeEntity> {
        return domainList.map { domainToEntity(it) }
    }
    
    fun entityListToDomainList(entityList: List<AnimeEntity>): List<Anime> {
        return entityList.map { entityToDomain(it) }
    }
    
}