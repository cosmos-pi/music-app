package com.example.musicapp.ui.player

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.musicapp.domain.repository.MusicRepository
import com.example.musicapp.media.MusicController
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PlayerViewModel @Inject constructor(
    private val musicController: MusicController,
    private val repository: MusicRepository
) : ViewModel() {

    val currentSong = musicController.currentSong
    val isPlaying = musicController.isPlaying

    val isLiked = currentSong.flatMapLatest { song ->
        song?.let { repository.isSongLiked(it.videoId) } ?: flowOf(false)
    }

    fun togglePlayPause() {
        if (isPlaying.value) {
            musicController.pause()
        } else {
            musicController.resume()
        }
    }

    fun toggleLike() {
        currentSong.value?.let { song ->
            viewModelScope.launch {
                repository.toggleLike(song)
            }
        }
    }
}
