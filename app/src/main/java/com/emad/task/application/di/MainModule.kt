package com.emad.task.application.di

import com.emad.core.di.localeModule
import com.emad.core.di.networkModule
import com.emad.task.features.home.di.walletModule
import org.koin.dsl.module

val mainModule = module {
    includes(networkModule)
    includes(localeModule)
    includes(walletModule)
}