package com.seekho.jikan.domain.entity

data class Anime(
    val malId: Int,
    val title: String,
    val titleEnglish: String?,
    val type: String?,
    val episodes: Int?,
    val status: String?,
    val duration: String?,
    val score: Double?,
    val scoredBy: Int?,
    val rank: Int?,
    val synopsis: String?,
    val imageUrl: String?,
    val largeImageUrl: String?,
    val genres: List<String>,
    val studios: List<String>,
    val trailerUrl: String?
)