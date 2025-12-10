package com.seekho.jikan.data.remote.dto

import com.google.gson.annotations.SerializedName

data class AnimeStudio(
    @SerializedName("mal_id")
    val malId: Int,
    
    @SerializedName("type")
    val type: String,
    
    @SerializedName("name")
    val name: String,
    
    @SerializedName("url")
    val url: String
)