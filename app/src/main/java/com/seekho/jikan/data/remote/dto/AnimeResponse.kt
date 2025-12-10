package com.seekho.jikan.data.remote.dto

import com.google.gson.annotations.SerializedName

data class AnimeResponse(
    @SerializedName("data")
    val data: List<AnimeDto>
)

data class AnimeDto(
    @SerializedName("mal_id")
    val malId: Int,
    
    @SerializedName("title")
    val title: String,
    
    @SerializedName("title_english")
    val titleEnglish: String?,
    
    @SerializedName("type")
    val type: String?,
    
    @SerializedName("episodes")
    val episodes: Int?,
    
    @SerializedName("status")
    val status: String?,
    
    @SerializedName("duration")
    val duration: String?,
    
    @SerializedName("score")
    val score: Double?,
    
    @SerializedName("scored_by")
    val scoredBy: Int?,
    
    @SerializedName("rank")
    val rank: Int?,
    
    @SerializedName("synopsis")
    val synopsis: String?,
    
    @SerializedName("images")
    val images: AnimeImages?,
    
    @SerializedName("genres")
    val genres: List<AnimeGenre>?,
    
    @SerializedName("studios")
    val studios: List<AnimeStudio>?,
    
    @SerializedName("trailer")
    val trailer: AnimeTrailer?
)