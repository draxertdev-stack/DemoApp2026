package com.jsxer17.demoapp2026.ui.map

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jsxer17.demoapp2026.data.remote.dto.VehicleResponse
import com.jsxer17.demoapp2026.data.repository.VehicleRepository
import com.jsxer17.demoapp2026.utils.Resource
import kotlinx.coroutines.launch

class MapViewModel(
    private val repository: VehicleRepository
) : ViewModel() {

    private val _vehiclesState = MutableLiveData<Resource<VehicleResponse>>()
    val vehiclesState: LiveData<Resource<VehicleResponse>> = _vehiclesState

    fun getVehicles() {
        viewModelScope.launch {
            _vehiclesState.value = Resource.Loading
            _vehiclesState.value = repository.getVehicles()
        }
    }
}
