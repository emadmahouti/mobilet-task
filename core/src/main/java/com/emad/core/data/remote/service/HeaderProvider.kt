package com.emad.core.data.remote.service

import com.emad.core.data.local.dataSource.InMemoryDataSource
import io.ktor.util.StringValues

class HeaderProvider(private val inMemoryDataSource: InMemoryDataSource) {
    private val tokenKey = "Authorization"

    operator fun invoke() = run {
        StringValues.build {
            val token = inMemoryDataSource.getToken()
            if(token != null)
                this[tokenKey] = token
        }
    }
}