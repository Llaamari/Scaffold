package com.example.scaffold.ui.screens

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.scaffold.ui.navigation.Routes

@Composable
fun ScaffoldApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {
        composable(route = Routes.HOME) {
            MainScreen(navController)
        }

        composable(route = Routes.INFO) {
            InfoScreen(navController)
        }

        composable(route = Routes.SETTINGS) {
            SettingsScreen(navController)
        }
    }
}
