package com.emad.core.di

import com.emad.core.data.remote.service.KtorService
import com.emad.core.data.remote.service.HeaderProvider
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.okhttp.OkHttp
import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient
import org.koin.dsl.module
import java.util.concurrent.TimeUnit

val networkModule = module {
    single { HeaderProvider(get()) }

    single<OkHttpClient> {
        OkHttpClient.Builder()
            .connectTimeout(5, TimeUnit.SECONDS)
            .readTimeout(5, TimeUnit.SECONDS)
            .writeTimeout(5, TimeUnit.SECONDS)
            .build()
    }

    single<HttpClientEngine> {
        OkHttp.create {
            this.preconfigured = get<OkHttpClient>()
        }
    }


    single<Json> {
        Json {
            explicitNulls = true
            ignoreUnknownKeys = true
            isLenient = true
            coerceInputValues = true
        }
    }

    single {
        KtorService(
            engine = get(),
            header = get(),
            jsonNegotiation = get(),
        )
    }
}
