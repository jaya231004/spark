package com.example.sparkmyability.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.delay
import com.example.sparkmyability.R

@Composable
fun SplashScreen(navController: NavController) {

    LaunchedEffect(true) {

        delay(2000)

        navController.navigate("home")

    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {

        Image(
            painter = painterResource(R.drawable.spark),
            contentDescription = "App Logo",
            modifier = Modifier.size(200.dp)
        )

    }

}