package com.example.ternakku.uicontroller.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.modeldata.DataTernak
import com.example.ternakku.repositori.RepositoryDataTernak
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

sealed interface StatusUiTernak {

    data class Success(
        val ternak: List<DataTernak>
    ) : StatusUiTernak

    data class Error(
        val message: String
    ) : StatusUiTernak

    object Loading : StatusUiTernak
}

class HomeViewModel(
    private val repositoryDataTernak: RepositoryDataTernak
) : ViewModel() {

    var listTernak: StatusUiTernak by
    mutableStateOf(StatusUiTernak.Loading)
        private set

    var keyword by mutableStateOf("")
        private set

    init {
        loadTernak()
    }

    fun updateKeyword(value: String) {
        keyword = value
    }

    fun hasilPencarian(
        data: List<DataTernak>
    ): List<DataTernak> {

        return data.filter {
            it.nama.contains(keyword, ignoreCase = true) ||
                    it.jenis.contains(keyword, ignoreCase = true)
        }
    }

    fun loadTernak() {

        viewModelScope.launch {

            listTernak = StatusUiTernak.Loading

            listTernak = try {

                StatusUiTernak.Success(
                    repositoryDataTernak.getDataTernak()
                )

            } catch (e: CancellationException) {
                throw e

            } catch (e: Exception) {

                StatusUiTernak.Error(
                    "Gagal memuat katalog ternak"
                )
            }
        }
    }
}