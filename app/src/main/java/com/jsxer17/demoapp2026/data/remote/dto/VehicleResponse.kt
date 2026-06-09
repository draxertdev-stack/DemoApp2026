package com.jsxer17.demoapp2026.data.remote.dto

data class VehicleResponse(
    val success: Boolean,
    val message: String,
    val data: List<VehicleDto>
)