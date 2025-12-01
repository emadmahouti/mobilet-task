package com.emad.task.features.home.presentation.intent

import com.emad.core.presentation.model.UIState
import com.emad.task.features.home.domain.model.WalletEntity
import com.emad.task.features.home.presentation.model.Type
import com.emad.task.features.home.presentation.model.WalletUiModel

data class WalletDataState(
    val walletItems: List<WalletUiModel> = emptyList<WalletUiModel>(),
    val uiState: UIState = UIState.Fetching(true),
    val selectedTab: Type = Type.CARD
)