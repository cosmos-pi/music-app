package com.example.musicapp.domain.repository

import com.example.musicapp.domain.model.Song
import kotlinx.coroutines.flow.Flow

interface MusicRepository {
    suspend fun searchSongs(query: String): List<Song>
    suspend fun getStreamUrl(videoId: String): String?
    
    // Local storage methods
    fun getLikedSongs(): Flow<List<Song>>
    suspend fun toggleLike(song: Song)
    fun isSongLiked(videoId: String): Flow<Boolean>
}
