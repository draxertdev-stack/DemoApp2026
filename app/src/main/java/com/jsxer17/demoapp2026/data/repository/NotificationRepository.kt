package com.jsxer17.demoapp2026.data.repository

import com.jsxer17.demoapp2026.data.remote.ApiServiceProvider
import com.jsxer17.demoapp2026.data.remote.dto.NotificationResponse
import com.jsxer17.demoapp2026.utils.Resource

class NotificationRepository {

    suspend fun getNotifications(): Resource<NotificationResponse> {
        return try {
            val response = ApiServiceProvider.notificationApi.getNotifications()
            if (response.isSuccessful) {
                Resource.Success(response.body()!!)
            } else {
                Resource.Error("Error al obtener notificaciones")
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Error desconocido")
        }
    }
}