package com.example.ternakku.apiservice

import com.example.ternakku.repositori.SessionManager
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor(
    private val sessionManager: SessionManager
) : Interceptor {

    override fun intercept(
        chain: Interceptor.Chain
    ): Response {

        val token = sessionManager.getToken()

        val request = chain.request()
            .newBuilder()

        if (!token.isNullOrBlank()) {
            request.header(
                "Authorization",
                "Bearer $token"
            )
        }

        return chain.proceed(request.build())
    }
}