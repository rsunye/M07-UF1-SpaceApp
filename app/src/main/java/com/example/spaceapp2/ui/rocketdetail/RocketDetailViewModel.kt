package com.example.spaceapp2.ui.rocketdetail

import Rocket
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.spaceapp2.domain.usecases.RocketRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class RocketDetailViewModel(
    private val rocketId: String,
    private val repository: RocketRepository
) : ViewModel(){

    private val _rocket = MutableStateFlow<Rocket?>(null)
    val rocket: StateFlow<Rocket?> = _rocket

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<Boolean>(false)
    val error: StateFlow<Boolean> = _error

    init {
        loadRocket()
    }

    internal fun loadRocket() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = false

            delay(2000)
            try {
                val result = repository.getRocketByID(rocketId)
                _rocket.value = result
                _isLoading.value = false
            }catch (e: Exception) {
                println("Error al llamar a la API: ${e.message}")
                _error.value = true
                _isLoading.value = false
            }
        }
    }

}