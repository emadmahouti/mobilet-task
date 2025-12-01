package com.emad.core.data.remote.util

import com.emad.core.data.remote.model.BaseResponse
import com.emad.core.data.remote.model.DataHolder
import io.ktor.client.call.body
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.ResponseException
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import kotlinx.serialization.json.Json
import kotlin.coroutines.cancellation.CancellationException



suspend inline fun <reified X> safeApiCall(crossinline call: suspend () -> HttpResponse): DataHolder<X> {
    val result = try {
        val response = call.invoke()
        if (response.status.value in 200 until 299) {
            val response: String = response.bodyAsText()
            val body = Json.decodeFromString<X>(response)
            body?.let {
                DataHolder.Success(body, null)
            } ?: run {
                DataHolder.Error("")
            }
        }
        else {
            println("Error: ${response.status}")
            DataHolder.Error("")
        }

    } catch (e: Exception) {
        println("Error: ${e.message}")
        if(e is CancellationException)
            throw e

        if (e is ResponseException) {
            DataHolder.Error("")
        } else {
            DataHolder.Error("")
        }
    }

    return result
}
