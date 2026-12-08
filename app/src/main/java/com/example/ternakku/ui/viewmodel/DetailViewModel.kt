package com.example.ternakku.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.data.TernakRepository
import com.example.ternakku.model.HewanDto
import com.example.ternakku.ui.navigation.DestinasiDetail
import kotlinx.coroutines.launch

sealed interface DetailUiState {
    object Loading : DetailUiState
    data class Success(val hewan: HewanDto) : DetailUiState
    data class Error(val message: String) : DetailUiState
}

class DetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repository: TernakRepository
) : ViewModel() {

    private val hewanId: Int = checkNotNull(savedStateHandle[DestinasiDetail.HEWAN_ID_ARG])

    var uiState: DetailUiState by mutableStateOf(DetailUiState.Loading)
        private set

    init {
        loadDetail()
    }

    fun loadDetail() {
        viewModelScope.launch {
            uiState = DetailUiState.Loading
            try {
                val data = repository.getHewanById(hewanId)
                uiState = if (data != null) {
                    DetailUiState.Success(data)
                } else {
                    DetailUiState.Error("Data hewan tidak ditemukan")
                }
            } catch (e: Exception) {
                uiState = DetailUiState.Error(e.message ?: "Gagal memuat detail")
            }
        }
    }

    fun deleteHewan(onDeleted: () -> Unit) {
        viewModelScope.launch {
            try {
                val res = repository.deleteHewan(hewanId)
                if (res.isSuccessful) onDeleted()
            } catch (e: Exception) {
                uiState = DetailUiState.Error("Gagal menghapus: ${e.message}")
            }
        }
    }
}