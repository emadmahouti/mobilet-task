package com.emad.task.features.home.presentation

import androidx.lifecycle.viewModelScope
import com.emad.core.presentation.model.UIState
import com.emad.core.presentation.BaseViewModel
import com.emad.core.presentation.util.catchStateIn
import com.emad.task.features.home.domain.model.WalletEntity
import com.emad.task.features.home.domain.useCase.GetWalletUseCase
import com.emad.task.features.home.presentation.intent.WalletDataState
import com.emad.task.features.home.presentation.intent.WalletEvent
import com.emad.task.features.home.presentation.mapper.toUi
import com.emad.task.features.home.presentation.model.Type
import com.emad.task.features.home.presentation.model.WalletUiModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class WalletViewModel(
    private val getWalletUseCase: GetWalletUseCase
) : BaseViewModel() {

    private val uiState: MutableStateFlow<UIState> = MutableStateFlow(UIState.Fetching(true))
    private val walletItemsFlow = MutableStateFlow<List<WalletUiModel>>(emptyList())
    private val tabSelectedFlow = MutableStateFlow(Type.CARD)
    private val _state = MutableStateFlow(WalletDataState())

    val state = combine(
        _state,
        walletItemsFlow,
        tabSelectedFlow,
        uiState,
    ) { state, walletItems, tabType, uiState ->
        state.copy(
            walletItems = filterTabResult(walletItems, tabType),
            selectedTab = tabType,
            uiState = uiState
        )
    }
        .onStart {
            onEvent(WalletEvent.GetWalletItems)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), WalletDataState())


    fun onEvent(event: WalletEvent) {
        when (event) {
            WalletEvent.GetWalletItems -> getWallets()
            is WalletEvent.SelectTab -> selectTab(event.type)
        }
    }

    private fun selectTab(type: Type) {
        viewModelScope.launch(Dispatchers.Main) {
            tabSelectedFlow.emit(type)
        }
    }

    private fun getWallets() {
        viewModelScope.launch(Dispatchers.Main) {
            postValue({ getWalletUseCase.invoke() }, { value ->
                walletItemsFlow.emit(value.toUi())
            }).catchStateIn(uiState)
        }
    }
}