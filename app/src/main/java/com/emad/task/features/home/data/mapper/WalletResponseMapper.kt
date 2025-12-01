package com.emad.task.features.home.data.mapper

import com.emad.task.features.home.data.model.WalletResponse
import com.emad.task.features.home.domain.model.WalletEntity


fun WalletResponse.map(): WalletEntity {
    return WalletEntity(
        id = this.id,
        number = this.number,
        label = this.label,
        balance = this.balance,
        bank = this.bank,
        depositType = this.depositType
    )
}
