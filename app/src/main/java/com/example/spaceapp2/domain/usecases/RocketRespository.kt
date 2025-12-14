package com.example.spaceapp2.domain.usecases

import Rocket
import android.util.Log
import com.example.spaceapp2.data.ApiClient.apiService
import com.example.spaceapp2.data.api.SpaceXApi

class RocketRepository() {

    suspend fun getRockets(): List<Rocket> {
        return try {
            apiService.getRockets()
        } catch (e: Exception) {
            Log.d("loadrocketsrepository","$e")
            emptyList()
        }
    }

    suspend fun getRocketByID(id: String): Rocket? {
        return try {
            apiService.getRocketById(id)
        } catch (e: Exception) {
            Log.d("loadrocketsrepository","$e")
            null
        }
    }
}