package com.emad.core.data.remote.service

import com.emad.core.BuildConfig
import io.ktor.client.HttpClient
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.api.createClientPlugin
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.headers
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.URLProtocol
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

class KtorService(
    private val engine: HttpClientEngine,
    private val header: HeaderProvider,
    private val jsonNegotiation: Json,
) {
    private val _client =
        HttpClient(engine = this.engine) {

            install(ContentNegotiation) {
                json(json = jsonNegotiation)
            }

            install(Logging) {
                logger = object : Logger {
                    override fun log(message: String) {
                        println(message)
                    }
                }
                level = LogLevel.ALL
            }

            defaultRequest {
                contentType(ContentType.Application.Json)
                headers { this.appendAll(header()) }
                url {
                    protocol = URLProtocol.HTTPS
                    host = "c96edcc4-12bc-4c9e-bc8f-b67eef422a04.mock.pstmn.io"

                }
            }
        }


    suspend fun client(block: suspend HttpClient.() -> HttpResponse): HttpResponse {
        return block.invoke(this._client)
    }
}