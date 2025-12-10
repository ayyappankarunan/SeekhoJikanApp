package com.seekho.jikan.data.remote.datasource

import com.seekho.jikan.data.remote.api.JikanApiService
import com.seekho.jikan.data.remote.dto.AnimeDto
import com.seekho.jikan.domain.common.NetworkResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Response
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AnimeRemoteDataSource @Inject constructor(
    private val apiService: JikanApiService
) {
    
    suspend fun getTopAnime(page: Int = 1): NetworkResult<List<AnimeDto>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getTopAnime(page = page)
                handleApiResponse(response) { it.data }
            } catch (e: IOException) {
                NetworkResult.Error("Network error: ${e.message}")
            } catch (e: Exception) {
                NetworkResult.Error("Unexpected error: ${e.message}")
            }
        }
    }
    
    suspend fun getAnimeDetails(animeId: Int): NetworkResult<AnimeDto> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getAnimeDetails(animeId)
                handleApiResponse(response) { it.data }
            } catch (e: IOException) {
                NetworkResult.Error("Network error: ${e.message}")
            } catch (e: Exception) {
                NetworkResult.Error("Unexpected error: ${e.message}")
            }
        }
    }
    
    suspend fun searchAnime(query: String, page: Int = 1): NetworkResult<List<AnimeDto>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.searchAnime(query, page)
                handleApiResponse(response) { it.data }
            } catch (e: IOException) {
                NetworkResult.Error("Network error: ${e.message}")
            } catch (e: Exception) {
                NetworkResult.Error("Unexpected error: ${e.message}")
            }
        }
    }
    
    private fun <T, R> handleApiResponse(
        response: Response<T>,
        transform: (T) -> R
    ): NetworkResult<R> {
        return try {
            if (response.isSuccessful) {
                response.body()?.let { body ->
                    NetworkResult.Success(transform(body))
                } ?: NetworkResult.Error("Empty response body")
            } else {
                when (response.code()) {
                    429 -> NetworkResult.Error("Rate limit exceeded. Please try again later.")
                    404 -> NetworkResult.Error("Anime not found")
                    500 -> NetworkResult.Error("Server error. Please try again later.")
                    else -> NetworkResult.Error("HTTP ${response.code()}: ${response.message()}")
                }
            }
        } catch (e: Exception) {
            NetworkResult.Error("Response parsing error: ${e.message}")
        }
    }
}