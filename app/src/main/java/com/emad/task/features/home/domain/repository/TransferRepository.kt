package com.emad.task.features.home.domain.repository

import com.emad.core.data.remote.model.DataHolder
import com.emad.task.features.home.domain.model.WalletEntity

interface TransferRepository {

    suspend fun getItems(): DataHolder<List<WalletEntity>>
}