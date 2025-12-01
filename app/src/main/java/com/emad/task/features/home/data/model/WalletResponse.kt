package com.emad.task.features.home.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class WalletResponse(

    @SerialName("id")
    val id: Int,

    @SerialName("number")
    val number: String,

    @SerialName("label")
    val label: String,

    @SerialName("type")
    val type: String? = null,

    @SerialName("balance")
    val balance: Double,

    @SerialName("bank")
    val bank: String,

    @SerialName("depositType")
    val depositType: String,
)