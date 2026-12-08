package com.example.ternakku.modeldata

import kotlinx.serialization.Serializable

@Serializable
data class LoginRequest(
    val username: String = "",
    val password: String = ""
)

@Serializable
data class LoginResponse(
    val token: String,
    val message: String = ""
)