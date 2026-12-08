package com.example.ternakku.uicontroller.viewmodel

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.ternakku.AplikasiTernak
import androidx.lifecycle.createSavedStateHandle

fun CreationExtras.aplikasiDataTernak(): AplikasiTernak =
    this[
        ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY
    ] as AplikasiTernak

object PenyediaViewModel {

    val Factory = viewModelFactory {

        initializer {
            LoginViewModel(
                aplikasiDataTernak()
                    .container.repositoryAuth
            )
        }

        initializer {
            HomeViewModel(
                aplikasiDataTernak()
                    .container.repositoryDataTernak
            )
        }

        initializer {
            EntryViewModel(
                aplikasiDataTernak()
                    .container.repositoryDataTernak
            )
        }

        initializer {
            DetailViewModel(
                createSavedStateHandle(),
                aplikasiDataTernak()
                    .container.repositoryDataTernak
            )
        }

        initializer {
            EditViewModel(
                createSavedStateHandle(),
                aplikasiDataTernak()
                    .container.repositoryDataTernak
            )
        }
    }
}