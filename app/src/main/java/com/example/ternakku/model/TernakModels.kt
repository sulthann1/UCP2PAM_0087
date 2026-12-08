package com.example.ternakku.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RegisterRequest(
    val username: String,
    val email: String,
    val password: String
)

@Serializable
data class LoginRequest(
    val email: String,
    val password: String
)

@Serializable
data class UserInfo(
    val id: String = "",
    val username: String = ""
)

@Serializable
data class RegisterResponse(
    val message: String = "",
    val data: AccountData? = null
)

@Serializable
data class AccountData(
    val id: String = "",
    val username: String = "",
    val email: String = ""
)

@Serializable
data class LoginResponse(
    val message: String = "",
    val token: String = "",
    val user: UserInfo? = null
)

@Serializable
data class HewanDto(
    @SerialName("id") val id: Int = 0,
    @SerialName("nama") val nama: String = "",
    @SerialName("jenis") val jenis: String = "",
    @SerialName("tanggal_lahir") val tanggalLahir: String? = null,
    @SerialName("harga") val harga: Int = 0,
    @SerialName("status") val status: String = "tersedia"
)

@Serializable
data class HewanRequest(
    @SerialName("nama") val nama: String,
    @SerialName("jenis") val jenis: String,
    @SerialName("tanggal_lahir") val tanggalLahir: String? = null,
    @SerialName("harga") val harga: Int,
    @SerialName("status") val status: String = "tersedia"
)

@Serializable
data class HewanListResponse(
    val success: Boolean = false,
    val message: String = "",
    val data: List<HewanDto> = emptyList()
)

@Serializable
data class HewanSingleResponse(
    val success: Boolean = false,
    val message: String = "",
    val data: HewanDto? = null
)

@Serializable
data class BasicResponse(
    val success: Boolean = false,
    val message: String = ""
)