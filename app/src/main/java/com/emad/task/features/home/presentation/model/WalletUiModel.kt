package com.emad.task.features.home.presentation.model

import androidx.compose.runtime.Immutable


@Immutable
data class WalletUiModel(
    val id: Int,
    val number: String,
    val label: String,
    val balance: String,
    val currency: String,
    val bankIcon: Int,
    val bank: String,
    val depositType: String,
)