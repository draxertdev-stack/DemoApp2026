package com.jsxer17.demoapp2026.data.remote

import com.jsxer17.demoapp2026.data.remote.api.AuthApi
import com.jsxer17.demoapp2026.data.remote.api.NotificationApi
import com.jsxer17.demoapp2026.data.remote.api.VehicleApi

object ApiServiceProvider {

    val authApi: AuthApi =
        RetrofitClient.retrofit.create(AuthApi::class.java)

    val vehicleApi: VehicleApi =
        RetrofitClient.retrofit.create(VehicleApi::class.java)

    val notificationApi: NotificationApi =
        RetrofitClient.retrofit.create(NotificationApi::class.java)

}