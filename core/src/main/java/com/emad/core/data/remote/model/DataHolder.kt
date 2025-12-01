package com.emad.core.data.remote.model

sealed class DataHolder<out T>(val message: String?) {
    class Success<T>(val data: T, message: String?): DataHolder<T>(message)
    class Error(message: String?): DataHolder<Nothing>(message)
}