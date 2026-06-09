package com.jsxer17.demoapp2026.ui.forgotpassword

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jsxer17.demoapp2026.data.remote.dto.ApiResponse
import com.jsxer17.demoapp2026.data.repository.AuthRepository
import com.jsxer17.demoapp2026.utils.Resource
import kotlinx.coroutines.launch

class ForgotPasswordViewModel(
    private val repository: AuthRepository
) : ViewModel() {

    private val _forgotState = MutableLiveData<Resource<ApiResponse>>()
    val forgotState: LiveData<Resource<ApiResponse>> = _forgotState

    fun forgotPassword(email: String) {
        viewModelScope.launch {
            _forgotState.value = Resource.Loading
            _forgotState.value = repository.forgotPassword(email)
        }
    }
}