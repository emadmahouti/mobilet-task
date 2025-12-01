package com.emad.task.features.home.domain.model

data class WalletEntity(
    val id: Int,
    val number: String,
    val label: String,
    val balance: Double,
    val bank: String,
    val depositType: String,
)