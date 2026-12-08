package com.example.ternakku.repositori

import com.example.ternakku.apiservice.ServiceApiTernak
import com.example.ternakku.modeldata.DataTernak
import com.example.ternakku.modeldata.TernakRequest
import retrofit2.Response

interface RepositoryDataTernak {

    suspend fun getDataTernak(): List<DataTernak>

    suspend fun getSatuTernak(id: Int): DataTernak

    suspend fun postDataTernak(
        data: TernakRequest
    ): Response<Unit>

    suspend fun editSatuTernak(
        id: Int,
        data: TernakRequest
    ): Response<Unit>

    suspend fun hapusSatuTernak(
        id: Int
    ): Response<Unit>
}

class JaringanRepositoryDataTernak(
    private val serviceApi: ServiceApiTernak
) : RepositoryDataTernak {

    override suspend fun getDataTernak() =
        serviceApi.getTernak()

    override suspend fun getSatuTernak(id: Int) =
        serviceApi.getSatuTernak(id)

    override suspend fun postDataTernak(
        data: TernakRequest
    ) = serviceApi.postTernak(data)

    override suspend fun editSatuTernak(
        id: Int,
        data: TernakRequest
    ) = serviceApi.editTernak(id, data)

    override suspend fun hapusSatuTernak(id: Int) =
        serviceApi.hapusTernak(id)
}