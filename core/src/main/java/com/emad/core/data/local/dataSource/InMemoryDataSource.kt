package com.emad.core.data.local.dataSource

import androidx.lifecycle.SavedStateHandle

class InMemoryDataSource(private val savedState: SavedStateHandle) {
    private val tokenKey = "token"

    fun setToken(token: String) {
        savedState[tokenKey] = token
    }

    fun removeToken() {
        savedState.remove<String>(tokenKey)
    }

    fun getToken(): String? {
        return savedState.get<String>(tokenKey)
    }
}