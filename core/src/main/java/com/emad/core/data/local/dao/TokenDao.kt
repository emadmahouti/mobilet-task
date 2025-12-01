package com.emad.core.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import com.emad.core.data.local.model.TokenDTO

@Dao
interface TokenDao {

    @Query("SELECT * FROM Token LIMIT 1")
    suspend fun getToken(): TokenDTO?


}