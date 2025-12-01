package com.emad.task.features.home.presentation.mapper

import com.emad.task.R
import com.emad.task.features.home.domain.model.WalletEntity
import com.emad.task.features.home.presentation.WalletViewModel
import com.emad.task.features.home.presentation.model.WalletUiModel
import java.text.DecimalFormat

fun List<WalletEntity>.toUi(): List<WalletUiModel> {
    return this.map { it ->
        WalletUiModel(
            id = it.id,
            number = it.number,
            label = it.label,
            balance = DecimalFormat("#,###").format(it.balance),
            currency = "ریال",
            bankIcon = it.bank.bankIconMapper(),
            bank = it.bank,
            depositType = it.depositType
        )
    }
}

// it can be enum instead of hard code string
private fun String.bankIconMapper(): Int {
    return when(this) {
        "SAMAN" -> R.drawable.saman
        "MELLI" -> R.drawable.meli
        "MELLAT" -> R.drawable.melat
        "SADERAT" -> R.drawable.saderat
        else -> 0
    }
}