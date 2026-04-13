package com.example.musicapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "liked_songs")
data class SongEntity(
    @PrimaryKey val videoId: String,
    val title: String,
    val artist: String,
    val album: String?,
    val duration: String?,
    val thumbnailUrl: String?,
    val addedAt: Long = System.currentTimeMillis()
)
