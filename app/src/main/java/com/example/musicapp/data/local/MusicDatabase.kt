package com.example.musicapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.musicapp.data.local.dao.SongDao
import com.example.musicapp.data.local.entity.SongEntity

@Database(entities = [SongEntity::class], version = 1)
abstract class MusicDatabase : RoomDatabase() {
    abstract val songDao: SongDao
}
