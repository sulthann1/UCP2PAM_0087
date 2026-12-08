package com.example.ternakku.data

import android.content.Context
import com.example.ternakku.network.AuthInterceptor
import com.example.ternakku.network.TernakApiService
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import java.util.concurrent.TimeUnit

interface AppContainer {
    val tokenManager: TokenManager
    val repository: TernakRepository
}

class DefaultAppContainer(context: Context) : AppContainer {
    private val baseUrl = "http://localhost:3000/api/v1/"

    override val tokenManager: TokenManager by lazy {
        TokenManager(context)
    }

    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val client = OkHttpClient.Builder()
        .addInterceptor(AuthInterceptor(tokenManager))
        .addInterceptor(logging)
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(15, TimeUnit.SECONDS)
        .build()

    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
    }

    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(baseUrl)
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .client(client)
        .build()

    private val apiService: TernakApiService by lazy {
        retrofit.create(TernakApiService::class.java)
    }

    override val repository: TernakRepository by lazy {
        NetworkTernakRepository(apiService)
    }
}