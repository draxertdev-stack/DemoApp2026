package com.jsxer17.demoapp2026.ui.notification

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jsxer17.demoapp2026.data.remote.dto.NotificationResponse
import com.jsxer17.demoapp2026.data.repository.NotificationRepository
import com.jsxer17.demoapp2026.utils.Resource
import kotlinx.coroutines.launch

class NotificationViewModel(
    private val repository: NotificationRepository
) : ViewModel() {

    private val _notificationsState = MutableLiveData<Resource<NotificationResponse>>()
    val notificationsState: LiveData<Resource<NotificationResponse>> = _notificationsState

    fun getNotifications() {
        viewModelScope.launch {
            _notificationsState.value = Resource.Loading
            _notificationsState.value = repository.getNotifications()
        }
    }
}
