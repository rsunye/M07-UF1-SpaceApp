package com.example.spaceapp2.ui.rocketdetail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.spaceapp2.domain.usecases.RocketRepository

class RocketDetailViewModelFactory(
    private val rocketId: String,
    private val repository: RocketRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(RocketDetailViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return RocketDetailViewModel(rocketId, repository) as T
        }
        throw IllegalArgumentException()
    }
}