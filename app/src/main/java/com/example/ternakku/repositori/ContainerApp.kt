package com.example.ternakku.repositori

import com.example.ternakku.apiservice.AuthInterceptor
import com.example.ternakku.apiservice.ServiceApiTernak
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit

interface ContainerApp {
    val repositoryDataTernak: RepositoryDataTernak
    val repositoryAuth: RepositoryAuth
    val sessionManager: SessionManager
}

class DefaultContainerApp : ContainerApp {

    private val baseUrl = "http://10.0.2.2:3000/"

    override val sessionManager = SessionManager()

    private val klien = OkHttpClient.Builder()
        .addInterceptor(
            AuthInterceptor(sessionManager)
        )
        .build()

    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
        coerceInputValues = true
    }

    private val retrofit = Retrofit.Builder()
        .baseUrl(baseUrl)
        .addConverterFactory(
            json.asConverterFactory(
                "application/json".toMediaType()
            )
        )
        .client(klien)
        .build()

    private val retrofitService: ServiceApiTernak by lazy {
        retrofit.create(ServiceApiTernak::class.java)
    }

    override val repositoryDataTernak:
            RepositoryDataTernak by lazy {

        JaringanRepositoryDataTernak(retrofitService)
    }

    override val repositoryAuth:
            RepositoryAuth by lazy {

        JaringanRepositoryAuth(
            retrofitService,
            sessionManager
        )
    }
}