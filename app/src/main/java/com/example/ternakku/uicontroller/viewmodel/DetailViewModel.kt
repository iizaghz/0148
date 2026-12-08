package com.example.ternakku.uicontroller.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.modeldata.DataTernak
import com.example.ternakku.repositori.RepositoryDataTernak
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class DetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryDataTernak: RepositoryDataTernak
) : ViewModel() {

    private val id: Int =
        checkNotNull(savedStateHandle["id"])

    var ternak by mutableStateOf<DataTernak?>(null)
        private set

    var errorMessage by mutableStateOf("")
        private set

    var isLoading by mutableStateOf(true)
        private set

    var isDeleting by mutableStateOf(false)
        private set

    var isDeleted by mutableStateOf(false)
        private set

    init {
        loadDetail()
    }

    fun loadDetail() {

        viewModelScope.launch {

            isLoading = true
            errorMessage = ""

            try {
                ternak =
                    repositoryDataTernak.getSatuTernak(id)

            } catch (e: CancellationException) {
                throw e

            } catch (e: Exception) {
                errorMessage = "Gagal memuat detail ternak"

            } finally {
                isLoading = false
            }
        }
    }

    fun hapusTernak() {

        if (isDeleting) return

        viewModelScope.launch {

            isDeleting = true
            errorMessage = ""

            try {

                val response =
                    repositoryDataTernak.hapusSatuTernak(id)

                if (response.isSuccessful) {
                    isDeleted = true
                } else {
                    errorMessage = "Gagal menghapus ternak"
                }

            } catch (e: CancellationException) {
                throw e

            } catch (e: Exception) {
                errorMessage = "Gagal menghubungi server"

            } finally {
                isDeleting = false
            }
        }
    }
}