package com.jsxer17.demoapp2026.data.remote.dto

data class VehicleDto(
    val id: Int,
    val plate: String,
    val speed: String,
    val latitude: Double,
    val longitude: Double,
    val angle: Float,
    val status: String
)