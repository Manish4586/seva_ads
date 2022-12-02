package com.android.manish.sevaads.core.navigation

sealed class Screen(val route: String) {

    object AdScreen : Screen("ad_screen")
    object SplashScreen : Screen("splash_screen")

}