package com.android.manish.sevaads.core.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.android.manish.sevaads.feature_ads.view.AdsScreen
import com.android.manish.sevaads.feature_splash.view.SplashScreen

@Composable
@androidx.camera.core.ExperimentalGetImage
fun AppNavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Screen.SplashScreen.route) {

        composable(route = Screen.AdScreen.route) { AdsScreen(viewModel = hiltViewModel()) }

        composable(route = Screen.SplashScreen.route) {
            SplashScreen(viewModel = hiltViewModel()) {
                navController.navigate(Screen.AdScreen.route) {
                    popUpTo(Screen.SplashScreen.route) { inclusive = true }
                    launchSingleTop = true
                }
            }
        }

    }
}