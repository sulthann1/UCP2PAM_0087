package com.example.ternakku.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.data.TernakRepository
import com.example.ternakku.ui.navigation.DestinasiEdit
import kotlinx.coroutines.launch

class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repository: TernakRepository
) : ViewModel() {

    private val hewanId: Int = checkNotNull(savedStateHandle[DestinasiEdit.HEWAN_ID_ARG])

    var formState by mutableStateOf(HewanFormState())
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    init {
        viewModelScope.launch {
            try {
                repository.getHewanById(hewanId)?.let {
                    formState = it.toFormState()
                }
            } catch (e: Exception) {
                errorMessage = "Gagal mengambil data: ${e.message}"
            }
        }
    }

    fun updateForm(newState: HewanFormState) {
        formState = newState
        errorMessage = null
    }

    fun updateHewan(onSuccess: () -> Unit) {
        if (!formState.isValid) return
        viewModelScope.launch {
            try {
                val res = repository.updateHewan(hewanId, formState.toRequest())
                if (res.isSuccessful) {
                    onSuccess()
                } else {
                    errorMessage = "Gagal memperbarui (${res.code()})"
                }
            } catch (e: Exception) {
                errorMessage = "Error jaringan: ${e.message}"
            }
        }
    }
}