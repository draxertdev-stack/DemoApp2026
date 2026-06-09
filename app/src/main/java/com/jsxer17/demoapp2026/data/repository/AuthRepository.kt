package com.jsxer17.demoapp2026.data.repository

import com.jsxer17.demoapp2026.data.remote.ApiServiceProvider
import com.jsxer17.demoapp2026.data.remote.dto.ApiResponse
import com.jsxer17.demoapp2026.data.remote.dto.ForgotPasswordRequest
import com.jsxer17.demoapp2026.data.remote.dto.LoginRequest
import com.jsxer17.demoapp2026.data.remote.dto.LoginResponse
import com.jsxer17.demoapp2026.utils.Resource

class AuthRepository {

    suspend fun login(
        email: String,
        password: String
    ): Resource<LoginResponse> {
        return try {
            val response = ApiServiceProvider.authApi.login(
                LoginRequest(email, password)
            )
            if (response.isSuccessful) {
                Resource.Success(response.body()!!)
            } else {
                Resource.Error("Credenciales incorrectas")
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Error")
        }
    }

    suspend fun forgotPassword(email: String): Resource<ApiResponse> {
        return try {
            val response = ApiServiceProvider.authApi.forgotPassword(
                ForgotPasswordRequest(email)
            )
            if (response.isSuccessful) {
                Resource.Success(response.body()!!)
            } else {
                Resource.Error("Error al procesar la solicitud")
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Error")
        }
    }
}