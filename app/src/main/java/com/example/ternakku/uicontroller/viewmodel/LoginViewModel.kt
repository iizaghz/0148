package com.example.ternakku.uicontroller.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.repositori.RepositoryAuth
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class LoginViewModel(
    private val repositoryAuth: RepositoryAuth
) : ViewModel() {

    var username by mutableStateOf("")
        private set

    var password by mutableStateOf("")
        private set

    var isLoading by mutableStateOf(false)
        private set

    var isSuccess by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf("")
        private set

    fun updateUsername(value: String) {
        username = value
    }

    fun updatePassword(value: String) {
        password = value
    }

    fun login() {

        if (isLoading) return

        if (username.isBlank() || password.isBlank()) {
            errorMessage = "Username dan password wajib diisi"
            return
        }

        viewModelScope.launch {

            isLoading = true
            errorMessage = ""

            try {
                repositoryAuth.login(
                    username.trim(),
                    password
                )

                password = ""
                isSuccess = true

            } catch (e: CancellationException) {
                throw e

            } catch (e: Exception) {
                errorMessage =
                    "Login gagal. Periksa akun atau koneksi."

            } finally {
                isLoading = false
            }
        }
    }
}