package com.emad.task.features.home.domain.useCase

import com.emad.core.data.remote.model.DataHolder
import com.emad.task.features.home.domain.model.WalletEntity

fun interface GetWalletUseCase: suspend () -> DataHolder<List<WalletEntity>>