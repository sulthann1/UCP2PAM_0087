package com.example.ternakku.ui.viewmodel

import com.example.ternakku.model.HewanDto
import com.example.ternakku.model.HewanRequest

data class HewanFormState(
    val nama: String = "",
    val jenis: String = "",
    val tanggalLahir: String = "",
    val harga: String = "",
    val status: String = "tersedia"
) {
    val isValid: Boolean
        get() = nama.isNotBlank() &&
                jenis.isNotBlank() &&
                (harga.toIntOrNull() ?: 0) > 0

    fun toRequest(): HewanRequest = HewanRequest(
        nama = nama.trim(),
        jenis = jenis.trim(),
        tanggalLahir = tanggalLahir.trim().ifBlank { null },
        harga = harga.toIntOrNull() ?: 0,
        status = status
    )
}

fun HewanDto.toFormState(): HewanFormState = HewanFormState(
    nama = nama,
    jenis = jenis,
    tanggalLahir = tanggalLahir ?: "",
    harga = harga.toString(),
    status = status
)