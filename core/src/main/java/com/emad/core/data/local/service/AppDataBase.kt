package com.emad.core.data.local.service

import androidx.room.Database
import androidx.room.RoomDatabase
import com.emad.core.data.local.dao.TokenDao
import com.emad.core.data.local.model.TokenDTO


@Database(entities = [TokenDTO::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun getTokenDao(): TokenDao
}

