package com.starshines.botwcompendium.di

import com.starshines.botwcompendium.data.remote.HyruleCompendiumApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.ANDROID
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.header
import io.ktor.http.HttpHeaders
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    private const val BASE_COMPENDIUM_URL = "https://api.hyrule-compendium.com/v3/compendium/"

    @Provides
    @Singleton
    fun provideHttpClient(): HttpClient {
        return HttpClient(OkHttp.create()) {
            defaultRequest {
                url(BASE_COMPENDIUM_URL)
                header(HttpHeaders.ContentType, "application/json")
            }

            install(ContentNegotiation) {
                json(
                    Json {
                        ignoreUnknownKeys = true
                        coerceInputValues = true
                    }
                )
            }

            install(Logging) {
                logger = Logger.ANDROID
                level = LogLevel.BODY
            }
        }
    }


    @Provides
    @Singleton
    fun provideHyruleCompendiumApi(httpClient: HttpClient): HyruleCompendiumApi {
        return HyruleCompendiumApi(
            httpClient = httpClient
        )
    }
}
