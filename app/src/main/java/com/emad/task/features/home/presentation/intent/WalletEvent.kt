package com.emad.task.features.home.presentation.intent

import com.emad.task.features.home.presentation.model.Type

sealed class WalletEvent {
    object GetWalletItems: WalletEvent()
    data class SelectTab(val type: Type): WalletEvent()
}