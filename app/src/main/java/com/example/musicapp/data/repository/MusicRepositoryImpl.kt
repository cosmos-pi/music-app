package com.example.musicapp.data.repository

import com.example.musicapp.data.remote.InnerTubeApi
import com.example.musicapp.domain.model.Song
import com.example.musicapp.domain.repository.MusicRepository
import javax.inject.Inject

class MusicRepositoryImpl @Inject constructor(
    private val api: InnerTubeApi,
    private val songDao: com.example.musicapp.data.local.dao.SongDao
) : MusicRepository {

    override suspend fun searchSongs(query: String): List<Song> {
        return api.search(query)
    }

    override suspend fun getStreamUrl(videoId: String): String? {
        return api.getStreamUrl(videoId)
    }

    override fun getLikedSongs(): kotlinx.coroutines.flow.Flow<List<Song>> {
        return songDao.getAllLikedSongs().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun toggleLike(song: Song) {
        val entity = song.toEntity()
        songDao.isSongLiked(song.videoId).first().let { isLiked ->
            if (isLiked) {
                songDao.deleteSong(entity)
            } else {
                songDao.insertSong(entity)
            }
        }
    }

    override fun isSongLiked(videoId: String): kotlinx.coroutines.flow.Flow<Boolean> {
        return songDao.isSongLiked(videoId)
    }
}

// Mapper functions
fun com.example.musicapp.data.local.entity.SongEntity.toDomain() = Song(
    id = videoId,
    title = title,
    artist = artist,
    album = album,
    duration = duration,
    thumbnailUrl = thumbnailUrl,
    videoId = videoId
)

fun Song.toEntity() = com.example.musicapp.data.local.entity.SongEntity(
    videoId = videoId,
    title = title,
    artist = artist,
    album = album,
    duration = duration,
    thumbnailUrl = thumbnailUrl
)
