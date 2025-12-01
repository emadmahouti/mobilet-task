package com.emad.task.features.home.presentation

import androidx.compose.runtime.MutableState
import androidx.lifecycle.viewModelScope
import com.emad.core.domain.model.UIState
import com.emad.core.presentation.BaseViewModel
import com.emad.core.presentation.util.catchStateIn
import com.emad.task.features.home.domain.model.WalletEntity
import com.emad.task.features.home.domain.useCase.GetWalletUseCase
import com.emad.task.features.home.presentation.intent.WalletDataState
import com.emad.task.features.home.presentation.intent.WalletEvent
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class WalletViewModel(
    private val getWalletUseCase: GetWalletUseCase
): BaseViewModel() {

    private val uiState: MutableStateFlow<UIState> = MutableStateFlow(UIState.Fetching(true))
    private val walletItemsFlow = MutableStateFlow<List<WalletEntity>>(emptyList())
    private val _state = MutableStateFlow(WalletDataState())

    val state = combine(
        _state,
        walletItemsFlow,
        uiState
    ) { state, walletItems, uiState ->
        state.copy(
            walletItems = walletItems,
            uiState = uiState
        )
    }
        .onStart {
            onEvent(WalletEvent.GetWalletItems)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), WalletDataState())


    fun onEvent(event: WalletEvent) {
        when(event) {
            WalletEvent.GetWalletItems -> getWallets()
        }
    }

    private fun getWallets() {
        viewModelScope.launch {
            postValue({getWalletUseCase.invoke()}, walletItemsFlow).catchStateIn(uiState)
        }
    }
}