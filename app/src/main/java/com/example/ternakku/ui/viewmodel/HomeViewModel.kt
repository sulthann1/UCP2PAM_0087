package com.example.ternakku.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.data.TernakRepository
import com.example.ternakku.data.TokenManager
import com.example.ternakku.model.HewanDto
import kotlinx.coroutines.launch

sealed interface HomeUiState {
    object Loading : HomeUiState
    data class Success(val listHewan: List<HewanDto>) : HomeUiState
    data class Error(val message: String) : HomeUiState
}

class HomeViewModel(
    private val repository: TernakRepository,
    private val tokenManager: TokenManager
) : ViewModel() {

    var uiState: HomeUiState by mutableStateOf(HomeUiState.Loading)
        private set

    var searchQuery by mutableStateOf("")
        private set

    private var allHewan: List<HewanDto> = emptyList()

    val currentUsername: String
        get() = tokenManager.getUsername()

    init {
        loadHewan()
    }

    fun loadHewan() {
        viewModelScope.launch {
            uiState = HomeUiState.Loading
            try {
                allHewan = repository.getAllHewan()
                applyFilter()
            } catch (e: Exception) {
                uiState = HomeUiState.Error(e.message ?: "Gagal memuat data ternak")
            }
        }
    }

    fun onSearchChange(query: String) {
        searchQuery = query
        if (uiState is HomeUiState.Success || allHewan.isNotEmpty()) {
            applyFilter()
        }
    }

    private fun applyFilter() {
        val filtered = if (searchQuery.isBlank()) {
            allHewan
        } else {
            val q = searchQuery.trim().lowercase()
            allHewan.filter {
                it.nama.lowercase().contains(q) ||
                        it.jenis.lowercase().contains(q) ||
                        it.status.lowercase().contains(q)
            }
        }
        uiState = HomeUiState.Success(filtered)
    }

    fun logout(onLoggedOut: () -> Unit) {
        tokenManager.clearSession()
        onLoggedOut()
    }
}