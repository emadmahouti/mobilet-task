package com.emad.task.features.home.presentation

import com.emad.task.features.home.presentation.model.Type
import com.emad.task.features.home.presentation.model.WalletTabUiModel
import com.emad.task.features.home.presentation.model.WalletUiModel

val getTabLists = listOf(
    WalletTabUiModel(
        title = "کارت",
        type = Type.CARD
    ),
    WalletTabUiModel(
        title = "سپرده",
        type = Type.DEPOSIT
    )
)

fun filterTabResult(list: List<WalletUiModel>, tabType: Type): List<WalletUiModel> {
    return when(tabType) {
        Type.CARD -> list.filter { items -> items.number.length == 16 }
        Type.DEPOSIT -> list.filter { items -> items.number.length != 16 }
    }
}