package com.example.ternakku.ui.viewmodel

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.ternakku.TernakKuApplication

fun CreationExtras.ternakKuApp(): TernakKuApplication =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as TernakKuApplication)

object PenyediaViewModel {
    val Factory = viewModelFactory {
        initializer { AuthViewModel(ternakKuApp().container.repository, ternakKuApp().container.tokenManager) }
        initializer { HomeViewModel(ternakKuApp().container.repository, ternakKuApp().container.tokenManager) }
        initializer { EntryViewModel(ternakKuApp().container.repository) }
        initializer { DetailViewModel(this.createSavedStateHandle(), ternakKuApp().container.repository) }
        initializer { EditViewModel(this.createSavedStateHandle(), ternakKuApp().container.repository) }
    }
}