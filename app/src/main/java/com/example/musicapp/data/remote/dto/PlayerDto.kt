package com.example.musicapp.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class PlayerResponse(
    val streamingData: StreamingData? = null,
    val videoDetails: VideoDetails? = null
)

@Serializable
data class StreamingData(
    val adaptiveFormats: List<AdaptiveFormat>? = null
)

@Serializable
data class AdaptiveFormat(
    val url: String? = null,
    val mimeType: String? = null,
    val contentLength: String? = null,
    val audioQuality: String? = null
)

@Serializable
data class VideoDetails(
    val title: String? = null,
    val author: String? = null,
    val videoId: String? = null,
    val thumbnail: Thumbnails? = null
)
