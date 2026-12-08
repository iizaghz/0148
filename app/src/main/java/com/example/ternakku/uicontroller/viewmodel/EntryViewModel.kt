package com.example.ternakku.uicontroller.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.modeldata.TernakRequest
import com.example.ternakku.repositori.RepositoryDataTernak
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class EntryViewModel(
    private val repositoryDataTernak: RepositoryDataTernak
) : ViewModel() {

    var nama by mutableStateOf("")
    var jenis by mutableStateOf("")
    var jumlah by mutableStateOf("")
    var harga by mutableStateOf("")

    var errorMessage by mutableStateOf("")
        private set

    var isLoading by mutableStateOf(false)
        private set

    var isSuccess by mutableStateOf(false)
        private set

    fun simpanTernak() {

        if (isLoading) return

        val jumlahInt = jumlah.toIntOrNull()
        val hargaDouble = harga.toDoubleOrNull()

        if (
            nama.isBlank() ||
            jenis.isBlank() ||
            jumlahInt == null ||
            hargaDouble == null ||
            jumlahInt < 0 ||
            !hargaDouble.isFinite() ||
            hargaDouble < 0
        ) {
            errorMessage = "Periksa kembali data ternak"
            return
        }

        viewModelScope.launch {

            isLoading = true
            errorMessage = ""

            try {

                val response =
                    repositoryDataTernak.postDataTernak(
                        TernakRequest(
                            nama = nama.trim(),
                            jenis = jenis.trim(),
                            jumlah = jumlahInt,
                            harga = hargaDouble
                        )
                    )

                if (response.isSuccessful) {
                    isSuccess = true
                } else {
                    errorMessage =
                        "Gagal menyimpan: ${response.code()}"
                }

            } catch (e: CancellationException) {
                throw e

            } catch (e: Exception) {
                errorMessage = "Gagal terhubung ke server"

            } finally {
                isLoading = false
            }
        }
    }
}