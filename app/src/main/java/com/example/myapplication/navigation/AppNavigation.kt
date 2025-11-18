package com.example.myapplication.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.myapplication.ui.ChatScreen
import com.example.myapplication.ui.screens.AboutScreen
import com.example.myapplication.ui.screens.HealthTipsScreen
import com.example.myapplication.ui.screens.SettingsScreen

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Chat.route
    ) {
        composable(Screen.Chat.route) {
            ChatScreen()
        }
        
        composable(Screen.HealthTips.route) {
            HealthTipsScreen()
        }
        
        composable(Screen.Settings.route) {
            SettingsScreen()
        }
        
        composable(Screen.About.route) {
            AboutScreen()
        }
    }
}

