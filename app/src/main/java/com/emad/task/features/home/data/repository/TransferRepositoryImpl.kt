package com.emad.task.features.home.data.repository

import com.emad.core.data.remote.model.DataHolder
import com.emad.core.data.remote.service.KtorService
import com.emad.core.data.remote.util.mapIfSuccess
import com.emad.core.data.remote.util.safeApiCall
import com.emad.task.features.home.data.mapper.map
import com.emad.task.features.home.data.model.WalletResponse
import com.emad.task.features.home.domain.model.WalletEntity
import com.emad.task.features.home.domain.repository.TransferRepository
import io.ktor.client.request.get

class TransferRepositoryImpl(
    private val ktorService: KtorService
): TransferRepository {

    override suspend fun getItems(): DataHolder<List<WalletEntity>> {
        return safeApiCall<List<WalletResponse>> {
            ktorService.client {
                this.get("getWallet")
            }
        }.mapIfSuccess { response ->
           response.map { it.map() }
        }
    }
}