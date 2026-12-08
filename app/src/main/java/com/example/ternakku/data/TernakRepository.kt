package com.example.ternakku.data

import com.example.ternakku.model.BasicResponse
import com.example.ternakku.model.HewanDto
import com.example.ternakku.model.HewanRequest
import com.example.ternakku.model.HewanSingleResponse
import com.example.ternakku.model.LoginRequest
import com.example.ternakku.model.LoginResponse
import com.example.ternakku.model.RegisterRequest
import com.example.ternakku.model.RegisterResponse
import com.example.ternakku.network.TernakApiService
import retrofit2.Response

interface TernakRepository {
    suspend fun register(request: RegisterRequest): Response<RegisterResponse>
    suspend fun login(request: LoginRequest): Response<LoginResponse>
    suspend fun getAllHewan(): List<HewanDto>
    suspend fun getHewanById(id: Int): HewanDto?
    suspend fun createHewan(request: HewanRequest): Response<HewanSingleResponse>
    suspend fun updateHewan(id: Int, request: HewanRequest): Response<HewanSingleResponse>
    suspend fun deleteHewan(id: Int): Response<BasicResponse>
}

class NetworkTernakRepository(
    private val apiService: TernakApiService
) : TernakRepository {
    override suspend fun register(request: RegisterRequest) = apiService.register(request)
    override suspend fun login(request: LoginRequest) = apiService.login(request)
    override suspend fun getAllHewan(): List<HewanDto> = apiService.getAllHewan().data
    override suspend fun getHewanById(id: Int): HewanDto? = apiService.getHewanById(id).data
    override suspend fun createHewan(request: HewanRequest) = apiService.createHewan(request)
    override suspend fun updateHewan(id: Int, request: HewanRequest) = apiService.updateHewan(id, request)
    override suspend fun deleteHewan(id: Int) = apiService.deleteHewan(id)
}