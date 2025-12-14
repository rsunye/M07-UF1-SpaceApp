package com.example.spaceapp2.data.api

import Rocket
import retrofit2.http.GET
import retrofit2.http.Path

interface SpaceXApi {
    @GET("v4/rockets")
    suspend fun getRockets(): List<Rocket>

    @GET("v4/rockets/{id}")
    suspend fun getRocketById(@Path("id")id: String): Rocket
}