package com.emad.task.features.home.di

import com.emad.task.features.home.domain.repository.TransferRepository
import com.emad.task.features.home.data.repository.TransferRepositoryImpl
import com.emad.task.features.home.domain.useCase.GetWalletUseCase
import com.emad.task.features.home.presentation.WalletViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val walletModule = module {
    factory<TransferRepository> { TransferRepositoryImpl(get()) }
    factory<GetWalletUseCase> { GetWalletUseCase(get<TransferRepository>()::getItems) }
    viewModel { WalletViewModel(get()) }
}