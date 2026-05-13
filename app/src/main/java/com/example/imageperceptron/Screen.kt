package com.example.imageperceptron

sealed class Screen(val route: String) {
    object SplashScreen: Screen("splash_screen")
    object MainScreen: Screen("main_screen")
    object ConfigScreen: Screen("config_screen")
    object ResultScreen: Screen("result_screen")
}
