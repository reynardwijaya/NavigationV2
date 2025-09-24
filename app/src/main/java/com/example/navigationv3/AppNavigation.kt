package com.example.navigationv3

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen1Route
    ) {
        composable<Screen1Route> {
            Screen1(navController = navController)
        }
        composable<Screen2Route> {
            Screen2(navController = navController)
        }
        composable<Screen3Route> {
            Screen3(navController = navController)
        }
    }
}