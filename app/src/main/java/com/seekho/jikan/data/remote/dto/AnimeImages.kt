package com.seekho.jikan.data.remote.dto

import com.google.gson.annotations.SerializedName

data class AnimeImages(
    @SerializedName("jpg")
    val jpg: ImageUrls?,
    
    @SerializedName("webp")
    val webp: ImageUrls?
)

data class ImageUrls(
    @SerializedName("image_url")
    val imageUrl: String?,
    
    @SerializedName("small_image_url")
    val smallImageUrl: String?,
    
    @SerializedName("large_image_url")
    val largeImageUrl: String?
)