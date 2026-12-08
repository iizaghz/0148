package com.example.ternakku.apiservice

import com.example.ternakku.modeldata.*
import retrofit2.Response
import retrofit2.http.*

interface ServiceApiTernak {

    @POST("api/auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): LoginResponse

    @GET("api/katalog")
    suspend fun getTernak(): List<DataTernak>

    @GET("api/katalog/{id}")
    suspend fun getSatuTernak(
        @Path("id") id: Int
    ): DataTernak

    @POST("api/katalog")
    suspend fun postTernak(
        @Body data: TernakRequest
    ): Response<Unit>

    @PUT("api/katalog/{id}")
    suspend fun editTernak(
        @Path("id") id: Int,
        @Body data: TernakRequest
    ): Response<Unit>

    @DELETE("api/katalog/{id}")
    suspend fun hapusTernak(
        @Path("id") id: Int
    ): Response<Unit>
}