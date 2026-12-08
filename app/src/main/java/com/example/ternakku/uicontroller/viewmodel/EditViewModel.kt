package com.example.ternakku.uicontroller.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.modeldata.TernakRequest
import com.example.ternakku.repositori.RepositoryDataTernak
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryDataTernak: RepositoryDataTernak
) : ViewModel() {

    private val id: Int =
        checkNotNull(savedStateHandle["id"])

    var nama by mutableStateOf("")
    var jenis by mutableStateOf("")
    var jumlah by mutableStateOf("")
    var harga by mutableStateOf("")

    var isLoading by mutableStateOf(true)
        private set

    var isReady by mutableStateOf(false)
        private set

    var isSuccess by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf("")
        private set

    init {
        loadData()
    }

    fun loadData() {

        viewModelScope.launch {

            isLoading = true
            errorMessage = ""

            try {

                val data =
                    repositoryDataTernak.getSatuTernak(id)

                nama = data.nama
                jenis = data.jenis
                jumlah = data.jumlah.toString()
                harga = data.harga.toString()

                isReady = true

            } catch (e: CancellationException) {
                throw e

            } catch (e: Exception) {
                errorMessage = "Gagal memuat data"

            } finally {
                isLoading = false
            }
        }
    }

    fun updateTernak() {

        if (isLoading || !isReady) return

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
            errorMessage = "Data tidak valid"
            return
        }

        viewModelScope.launch {

            isLoading = true
            errorMessage = ""

            try {

                val response =
                    repositoryDataTernak.editSatuTernak(
                        id,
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
                    errorMessage = "Gagal memperbarui data"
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