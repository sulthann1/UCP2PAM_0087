package com.example.ternakku.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.data.TernakRepository
import kotlinx.coroutines.launch

class EntryViewModel(private val repository: TernakRepository) : ViewModel() {
    var formState by mutableStateOf(HewanFormState())
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    fun updateForm(newState: HewanFormState) {
        formState = newState
        errorMessage = null
    }

    fun saveHewan(onSuccess: () -> Unit) {
        if (!formState.isValid) return
        viewModelScope.launch {
            try {
                val res = repository.createHewan(formState.toRequest())
                if (res.isSuccessful) {
                    onSuccess()
                } else {
                    errorMessage = "Gagal menyimpan (${res.code()})"
                }
            } catch (e: Exception) {
                errorMessage = "Error jaringan: ${e.message}"
            }
        }
    }
}