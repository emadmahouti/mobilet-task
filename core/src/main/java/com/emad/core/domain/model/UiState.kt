package com.emad.core.domain.model

import androidx.compose.runtime.Immutable

@Immutable
sealed class UIState {
    @Immutable
    data class Failure(val message: String?) : UIState()
    @Immutable
    data class Fetching(val isLoading: Boolean) : UIState()
    @Immutable
    data object NoData : UIState()
}