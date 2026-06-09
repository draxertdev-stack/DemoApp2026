package com.jsxer17.demoapp2026.data.remote.api

import com.jsxer17.demoapp2026.data.remote.dto.VehicleResponse
import retrofit2.Response
import retrofit2.http.GET

interface VehicleApi {

    @GET("api/v1/vehicles")
    suspend fun getVehicles(): Response<VehicleResponse>

}