package com.emad.task.features.home.presentation.intent

import com.emad.core.domain.model.UIState
import com.emad.task.features.home.domain.model.WalletEntity

data class WalletDataState(
    val walletItems: List<WalletEntity> = emptyList<WalletEntity>(),
    val uiState: UIState = UIState.Fetching(true)
)