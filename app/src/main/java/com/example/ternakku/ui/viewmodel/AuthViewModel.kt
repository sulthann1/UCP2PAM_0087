package com.example.ternakku.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.data.TernakRepository
import com.example.ternakku.data.TokenManager
import com.example.ternakku.model.LoginRequest
import com.example.ternakku.model.RegisterRequest
import kotlinx.coroutines.launch

data class AuthUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val successMessage: String? = null
)

class AuthViewModel(
    private val repository: TernakRepository,
    private val tokenManager: TokenManager
) : ViewModel() {

    var uiState by mutableStateOf(AuthUiState())
        private set

    fun clearMessages() {
        uiState = uiState.copy(errorMessage = null, successMessage = null)
    }

    fun login(email: String, password: String, onSuccess: () -> Unit) {
        if (email.isBlank() || password.isBlank()) {
            uiState = uiState.copy(errorMessage = "Email dan password wajib diisi")
            return
        }
        viewModelScope.launch {
            uiState = AuthUiState(isLoading = true)
            try {
                val res = repository.login(LoginRequest(email.trim(), password))
                if (res.isSuccessful && res.body()?.token?.isNotBlank() == true) {
                    val body = res.body()!!
                    tokenManager.saveSession(body.token, body.user?.username ?: "")
                    uiState = AuthUiState(isLoading = false)
                    onSuccess()
                } else {
                    uiState = AuthUiState(errorMessage = "Login gagal (${res.code()}): periksa email atau password")
                }
            } catch (e: Exception) {
                uiState = AuthUiState(errorMessage = "Koneksi gagal: ${e.message}")
            }
        }
    }

    fun register(username: String, email: String, password: String, onSuccess: () -> Unit) {
        if (username.length < 3 || email.isBlank() || password.length < 8) {
            uiState = uiState.copy(errorMessage = "Username minimal 3 karakter, password minimal 8 karakter")
            return
        }
        viewModelScope.launch {
            uiState = AuthUiState(isLoading = true)
            try {
                val res = repository.register(RegisterRequest(username.trim(), email.trim(), password))
                if (res.isSuccessful) {
                    uiState = AuthUiState(successMessage = "Registrasi berhasil, silakan masuk")
                    onSuccess()
                } else {
                    uiState = AuthUiState(errorMessage = "Registrasi gagal (${res.code()})")
                }
            } catch (e: Exception) {
                uiState = AuthUiState(errorMessage = "Koneksi gagal: ${e.message}")
            }
        }
    }
}