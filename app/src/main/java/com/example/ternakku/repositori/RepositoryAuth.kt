package com.example.ternakku.repositori

import com.example.ternakku.apiservice.ServiceApiTernak
import com.example.ternakku.modeldata.LoginRequest

interface RepositoryAuth {

    suspend fun login(
        username: String,
        password: String
    )

    fun logout()
}

class JaringanRepositoryAuth(
    private val serviceApi: ServiceApiTernak,
    private val sessionManager: SessionManager
) : RepositoryAuth {

    override suspend fun login(
        username: String,
        password: String
    ) {
        val response = serviceApi.login(
            LoginRequest(username, password)
        )

        require(response.token.isNotBlank()) {
            "Token tidak tersedia"
        }

        sessionManager.saveToken(response.token)
    }

    override fun logout() {
        sessionManager.clearToken()
    }
}