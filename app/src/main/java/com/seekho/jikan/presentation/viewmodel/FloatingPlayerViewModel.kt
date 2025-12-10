package com.seekho.jikan.presentation.viewmodel

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class FloatingPlayerViewModel @Inject constructor() : ViewModel() {
    
    private val _offsetX = MutableStateFlow(0f)
    val offsetX: StateFlow<Float> = _offsetX.asStateFlow()
    
    private val _offsetY = MutableStateFlow(0f)
    val offsetY: StateFlow<Float> = _offsetY.asStateFlow()
    
    private val _playbackPos = MutableStateFlow(0f)
    val playbackPos: StateFlow<Float> = _playbackPos.asStateFlow()
    
    fun updateXOffset(newX: Float) {
        _offsetX.value = newX
    }
    
    fun updateYOffset(newY: Float) {
        _offsetY.value = newY
    }
    
    fun updatePlaybackPos(position: Float) {
        _playbackPos.value = position
    }
    
    fun extractYoutubeId(url: String): String {
        return when {
            url.contains("embed/") -> {
                url.substringAfter("embed/").substringBefore("?")
            }
            url.contains("watch?v=") -> {
                url.substringAfter("watch?v=").substringBefore("&")
            }
            url.contains("youtu.be/") -> {
                url.substringAfter("youtu.be/").substringBefore("?")
            }
            else -> url // Assume it's already a video ID
        }
    }
}