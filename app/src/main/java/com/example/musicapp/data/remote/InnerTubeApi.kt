package com.example.musicapp.data.remote

import com.example.musicapp.domain.model.Song
import io.ktor.client.HttpClient
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class InnerTubeApi @Inject constructor(
    private val client: HttpClient
) {
    private val baseUrl = "https://music.youtube.com/youtubei/v1"
    private val apiKey = "AIzaSyAO_FJ2SlqU8Q4STEHLGCilw_Y9_11qcW8"

    suspend fun search(query: String): List<Song> {
        val response: com.example.musicapp.data.remote.dto.SearchResponse = client.post("$baseUrl/search?key=$apiKey") {
            contentType(ContentType.Application.Json)
            setBody(
                mapOf(
                    "context" to mapOf(
                        "client" to mapOf(
                            "clientName" to "WEB_REMIX",
                            "clientVersion" to "1.20231214.01.00"
                        )
                    ),
                    "query" to query,
                    "params" to "EgWKAQIIAWoKEAEYAxACGAYQBA%3D%3D" // Filter for Songs
                )
            )
        }.body()

        return response.contents?.tabbedSearchResultsRenderer?.tabs?.getOrNull(0)
            ?.tabRenderer?.content?.sectionListRenderer?.contents
            ?.firstOrNull { it.musicShelfRenderer != null }
            ?.musicShelfRenderer?.contents?.mapNotNull { item ->
                item.musicResponsiveListItemRenderer?.let { renderer ->
                    Song(
                        id = renderer.videoId ?: "",
                        title = renderer.flexColumns?.getOrNull(0)?.musicResponsiveListItemFlexColumnRenderer?.text?.runs?.getOrNull(0)?.text ?: "Unknown",
                        artist = renderer.flexColumns?.getOrNull(1)?.musicResponsiveListItemFlexColumnRenderer?.text?.runs?.getOrNull(0)?.text ?: "Unknown",
                        album = renderer.flexColumns?.getOrNull(1)?.musicResponsiveListItemFlexColumnRenderer?.text?.runs?.getOrNull(2)?.text,
                        duration = renderer.flexColumns?.getOrNull(1)?.musicResponsiveListItemFlexColumnRenderer?.text?.runs?.lastOrNull()?.text,
                        thumbnailUrl = renderer.thumbnail?.musicThumbnailRenderer?.thumbnail?.thumbnails?.lastOrNull()?.url,
                        videoId = renderer.videoId ?: ""
                    )
                }
            } ?: emptyList()
    }

    suspend fun getStreamUrl(videoId: String): String? {
        val response: com.example.musicapp.data.remote.dto.PlayerResponse = client.post("$baseUrl/player?key=$apiKey") {
            contentType(ContentType.Application.Json)
            setBody(
                mapOf(
                    "context" to mapOf(
                        "client" to mapOf(
                            "clientName" to "ANDROID_MUSIC",
                            "clientVersion" to "6.31.55"
                        )
                    ),
                    "videoId" to videoId
                )
            )
        }.body()

        // Filter for audio-only streams (e.g., audio/mp4 or audio/webm)
        return response.streamingData?.adaptiveFormats
            ?.filter { it.mimeType?.startsWith("audio/") == true }
            ?.maxByOrNull { it.audioQuality ?: "" }
            ?.url
    }
}
