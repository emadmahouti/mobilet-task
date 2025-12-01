package com.emad.task.features.home.presentation.model

enum class Type {
    CARD,
    DEPOSIT
}

data class WalletTabUiModel(
    val title: String,
    val type: Type
)