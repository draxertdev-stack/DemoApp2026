package com.jsxer17.demoapp2026.data.remote.api

import com.jsxer17.demoapp2026.data.remote.dto.ApiResponse
import com.jsxer17.demoapp2026.data.remote.dto.ForgotPasswordRequest
import com.jsxer17.demoapp2026.data.remote.dto.LoginRequest
import com.jsxer17.demoapp2026.data.remote.dto.LoginResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {

    @POST("api/v1/auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<LoginResponse>

    @POST("api/v1/auth/forgot")
    suspend fun forgotPassword(
        @Body request: ForgotPasswordRequest
    ): Response<ApiResponse>

}