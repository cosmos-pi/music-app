package com.example.musicapp.domain.model

data class Song(
    val id: String,
    val title: String,
    val artist: String,
    val album: String?,
    val duration: String?,
    val thumbnailUrl: String?,
    val videoId: String
)

data class Artist(
    val id: String,
    val name: String,
    val thumbnailUrl: String?
)

data class Album(
    val id: String,
    val title: String,
    val artist: String,
    val thumbnailUrl: String?
)
