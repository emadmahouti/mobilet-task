package com.emad.core.data.local.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Token")
data class TokenDTO(

    @PrimaryKey(autoGenerate = false)
    val id: Int = 1,

    val token: String
)