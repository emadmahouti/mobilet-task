package com.emad.task.features.home.domain.model

import androidx.compose.runtime.Immutable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

data class WalletEntity(
    val id: Int,
    val number: String,
    val label: String,
    val balance: Double,
    val bank: String,
    val depositType: String,
)