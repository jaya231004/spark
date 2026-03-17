package com.example.sparkmyability.ui.components

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.navigation.NavController

data class BottomItem(
    val name: String,
    val route: String,
    val icon: ImageVector
)

@Composable
fun BottomNavBar(navController: NavController) {

    val items = listOf(
        BottomItem("Home","home", Icons.Default.Home),
        BottomItem("Tips","tips", Icons.Default.List),
        BottomItem("Products","products", Icons.Default.ShoppingCart),
        BottomItem("Profile","profile", Icons.Default.Person)
    )

    NavigationBar {

        items.forEach { item ->

            NavigationBarItem(
                selected = false,
                onClick = { navController.navigate(item.route) },
                icon = { Icon(item.icon, contentDescription = item.name) },
                label = { Text(item.name) }
            )

        }

    }

}