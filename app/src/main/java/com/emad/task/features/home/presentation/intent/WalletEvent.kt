package com.emad.task.features.home.presentation.intent

sealed class WalletEvent {
    object GetWalletItems: WalletEvent()
}