package com.jsxer17.demoapp2026.data.remote.api

import com.jsxer17.demoapp2026.data.remote.dto.NotificationResponse
import retrofit2.Response
import retrofit2.http.GET

interface NotificationApi {

    @GET("api/v1/notifications")
    suspend fun getNotifications(): Response<NotificationResponse>

}