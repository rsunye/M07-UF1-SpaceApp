package com.example.spaceapp2.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.spaceapp2.domain.usecases.RocketRepository
import com.example.spaceapp2.ui.login.LoginScreen
import com.example.spaceapp2.ui.rocketdetail.RocketDetailScreen
import com.example.spaceapp2.ui.rocketdetail.RocketDetailViewModel
import com.example.spaceapp2.ui.rocketdetail.RocketDetailViewModelFactory
import com.example.spaceapp2.ui.rocketlist.RocketListScreen
import com.example.spaceapp2.ui.rocketlist.RocketListViewModel
import com.example.spaceapp2.ui.rocketlist.RocketListViewModelFactory
import com.example.spaceapp2.ui.splash.SplashScreen

@Composable
fun SpaceAppsNavGraph(repository: RocketRepository) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screens.Splash.route
    ) {
        composable(Screens.Splash.route) {
            SplashScreen(
                onSplashComplete = {
                    navController.navigate(Screens.Login.route) {
                        popUpTo(Screens.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screens.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screens.RocketList.route) {
                        popUpTo(Screens.Login.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screens.RocketList.route) {
            val viewModel: RocketListViewModel = viewModel(
                factory = RocketListViewModelFactory(repository)
            )
            RocketListScreen(
                viewModel = viewModel,
                onLogout = {
                    navController.navigate(Screens.Login.route) {
                        popUpTo(Screens.RocketList.route) { inclusive = true }
                    }
                },
                onRocketClick = { rocket ->
                    navController.navigate("${Screens.RocketDetail.route}/${rocket.id}")
                }
            )
        }

        composable(
            route = "${Screens.RocketDetail.route}/{rocketId}",
            arguments = listOf(navArgument("rocketId") { type = NavType.StringType })
        ) { backStackEntry ->
            val rocketId = backStackEntry.arguments?.getString("rocketId") ?: ""

           val viewModel: RocketDetailViewModel = viewModel(
               factory = RocketDetailViewModelFactory(
                   rocketId,
                   repository
               )
           )

            RocketDetailScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}


sealed class Screens(val route: String) {
    object Splash : Screens("splash")
    object Login : Screens("login")
    object RocketList : Screens("rocket_list")
    object RocketDetail : Screens("rocket_detail")
}