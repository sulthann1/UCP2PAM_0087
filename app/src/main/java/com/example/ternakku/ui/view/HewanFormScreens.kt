package com.example.ternakku.ui.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ternakku.ui.viewmodel.EditViewModel
import com.example.ternakku.ui.viewmodel.EntryViewModel
import com.example.ternakku.ui.viewmodel.HewanFormState
import com.example.ternakku.ui.viewmodel.PenyediaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EntryScreen(
    onNavigateBack: () -> Unit,
    viewModel: EntryViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tambah Data Hewan") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                }
            )
        }
    ) { innerPadding ->
        HewanFormBody(
            formState = viewModel.formState,
            errorMessage = viewModel.errorMessage,
            onFormChange = viewModel::updateForm,
            onSaveClick = { viewModel.saveHewan(onNavigateBack) },
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditScreen(
    onNavigateBack: () -> Unit,
    viewModel: EditViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Edit Data Hewan") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                }
            )
        }
    ) { innerPadding ->
        HewanFormBody(
            formState = viewModel.formState,
            errorMessage = viewModel.errorMessage,
            onFormChange = viewModel::updateForm,
            onSaveClick = { viewModel.updateHewan(onNavigateBack) },
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@Composable
fun HewanFormBody(
    formState: HewanFormState,
    errorMessage: String?,
    onFormChange: (HewanFormState) -> Unit,
    onSaveClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedTextField(
            value = formState.nama,
            onValueChange = { onFormChange(formState.copy(nama = it)) },
            label = { Text("Nama Hewan") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = formState.jenis,
            onValueChange = { onFormChange(formState.copy(jenis = it)) },
            label = { Text("Jenis (mis. Sapi, Kambing)") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = formState.tanggalLahir,
            onValueChange = { onFormChange(formState.copy(tanggalLahir = it)) },
            label = { Text("Tanggal Lahir (YYYY-MM-DD, opsional)") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = formState.harga,
            onValueChange = { onFormChange(formState.copy(harga = it)) },
            label = { Text("Harga (Rp)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Row {
            FilterChip(
                selected = formState.status == "tersedia",
                onClick = { onFormChange(formState.copy(status = "tersedia")) },
                label = { Text("Tersedia") }
            )
            Spacer(Modifier.width(8.dp))
            FilterChip(
                selected = formState.status == "terjual",
                onClick = { onFormChange(formState.copy(status = "terjual")) },
                label = { Text("Terjual") }
            )
        }
        errorMessage?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        Button(
            onClick = onSaveClick,
            enabled = formState.isValid,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Simpan Data Hewan")
        }
    }
}