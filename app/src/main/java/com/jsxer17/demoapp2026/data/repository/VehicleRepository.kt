package com.jsxer17.demoapp2026.data.repository

import com.jsxer17.demoapp2026.data.remote.ApiServiceProvider
import com.jsxer17.demoapp2026.data.remote.dto.VehicleResponse
import com.jsxer17.demoapp2026.utils.Resource

class VehicleRepository {

    suspend fun getVehicles(): Resource<VehicleResponse> {
        return try {
            val response = ApiServiceProvider.vehicleApi.getVehicles()
            if (response.isSuccessful) {
                Resource.Success(response.body()!!)
            } else {
                Resource.Error("Error al obtener vehículos")
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Error desconocido")
        }
    }
}