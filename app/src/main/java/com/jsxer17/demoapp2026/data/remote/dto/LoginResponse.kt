package com.jsxer17.demoapp2026.data.remote.dto

data class LoginResponse(
    val success: Boolean,
    val message: String,
    val data: LoginData?
)