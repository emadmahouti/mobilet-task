package com.emad.core.data.local.service

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase

class DataBaseService(context: Context) {
    val db = Room.databaseBuilder(
        context,
        AppDatabase::class.java, "database-name"
    ).build()
}