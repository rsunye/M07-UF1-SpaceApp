package com.example.spaceapp2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.remember
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.spaceapp2.data.ApiClient
import com.example.spaceapp2.data.api.SpaceXApi
import com.example.spaceapp2.navigation.SpaceAppsNavGraph
import com.example.spaceapp2.domain.usecases.RocketRepository
import com.example.spaceapp2.theme.SpaceAppsTheme
import com.example.spaceapp2.viewmodel.RocketViewModel
import com.example.spaceapp2.viewmodel.RocketViewModelFactory
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : ComponentActivity() {
    private val rocketRepository by lazy {
        RocketRepository()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SpaceAppsTheme {
                SpaceAppsNavGraph(repository = rocketRepository)
            }
        }
    }
}