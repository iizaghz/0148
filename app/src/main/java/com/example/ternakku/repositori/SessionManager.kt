package com.example.ternakku.repositori

class SessionManager {

    @Volatile
    private var token: String? = null

    fun saveToken(token: String) {
        this.token = token
    }

    fun getToken(): String? {
        return token
    }

    fun clearToken() {
        token = null
    }

    fun isLoggedIn(): Boolean {
        return !token.isNullOrBlank()
    }
}