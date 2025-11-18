package com.example.myapplication.navigation

sealed class Screen(val route: String, val title: String) {
    object Chat : Screen("chat", "Health Chat")
    object About : Screen("about", "About")
    object Settings : Screen("settings", "Settings")
    object HealthTips : Screen("health_tips", "Health Tips")
}

