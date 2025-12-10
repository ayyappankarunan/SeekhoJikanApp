package com.seekho.jikan.data.remote.dto

import com.google.gson.annotations.SerializedName

data class AnimeTrailer(
    @SerializedName("youtube_id")
    val youtubeId: String?,
    
    @SerializedName("url")
    val url: String?,
    
    @SerializedName("embed_url")
    val embedUrl: String?
)