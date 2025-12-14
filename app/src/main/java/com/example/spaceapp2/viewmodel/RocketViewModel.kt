package com.example.spaceapp2.viewmodel

import Rocket
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.spaceapp2.domain.usecases.RocketRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class RocketViewModel(private val repository: RocketRepository) : ViewModel() {

    private val _rockets = MutableStateFlow<List<Rocket>>(emptyList())
    val rockets: StateFlow<List<Rocket>> = _rockets

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private var allRockets = emptyList<Rocket>()

    init {
        loadRockets()
    }

    fun loadRockets() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            delay(10000)
            try {
                val result = repository.getRockets()
                if (result.isNotEmpty()) {
                    allRockets = result
                    _rockets.value = result
                    _isLoading.value = false
                } else {
                    _error.value = "No se pudieron cargar los cohetes"
                    _isLoading.value = false
                }
            }catch (e: Exception) {
                println("Error al llamar a la API: ${e.message}")
                _isLoading.value = false
            }


           // _isLoading.value = false
        }
    }

    fun filterRockets(query: String, showOnlyActive: Boolean) {
        val filtered = allRockets.filter { rocket ->
            val matchesQuery = query.isEmpty() ||
                    rocket.rocketName.contains(query, ignoreCase = true)
            val matchesActive = !showOnlyActive || rocket.active
            matchesQuery && matchesActive
        }
        _rockets.value = filtered
    }

    fun clearError() {
        _error.value = null
    }
}

// Factory para crear el ViewModel
class RocketViewModelFactory(private val repository: RocketRepository) {
    fun create(): RocketViewModel {
        return RocketViewModel(repository)
    }
}