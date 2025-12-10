package com.seekho.jikan.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "anime")
data class AnimeEntity(
    @PrimaryKey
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
    val genres: String,
    val studios: String,
    val trailerUrl: String?,
    val lastUpdated: Long = System.currentTimeMillis()
)