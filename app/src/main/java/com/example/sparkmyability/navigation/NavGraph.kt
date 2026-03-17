package com.example.sparkmyability.navigation

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.sparkmyability.ui.screens.*
import com.example.sparkmyability.ui.components.BottomNavBar

@Composable
fun NavGraph() {

    val navController = rememberNavController()

    Scaffold(
        bottomBar = { BottomNavBar(navController) }
    ) { padding ->

        NavHost(
            navController = navController,
            startDestination = "splash"
        ) {

            composable("splash") {
                SplashScreen(navController)
            }

            composable("home") {
                HomeScreen(navController)
            }

            composable("tips") {
                TipsScreen()
            }

            composable("products") {
                ProductScreen()
            }

            composable("profile") {
                ProfileScreen()
            }

        }

    }

}