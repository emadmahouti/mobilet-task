package com.emad.core.di

import androidx.room.RoomDatabase
import com.emad.core.data.local.dao.TokenDao
import com.emad.core.data.local.dataSource.InMemoryDataSource
import com.emad.core.data.local.service.AppDatabase
import com.emad.core.data.local.service.DataBaseService
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val localeModule = module {
    single<AppDatabase> { DataBaseService(androidContext()).db }
    single { InMemoryDataSource(get()) }

    factory<TokenDao> { get<AppDatabase>().getTokenDao() }
}