package com.example.sparkmyability.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.sparkmyability.R

data class Category(
    val name: String,
    val image: Int,
    val route: String
)

@Composable
fun HomeScreen(navController: NavController) {

    val categories = listOf(

        Category("Beauty Tips", R.drawable.beautytips, "tips"),
        Category("Skincare", R.drawable.skincare, "products"),
        Category("Hair Oil", R.drawable.hairoil, "products"),
        Category("Lipstick", R.drawable.lipstick, "products"),
        Category("Makeup Kit", R.drawable.makeupkit, "products")

    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Image(
                painter = painterResource(R.drawable.spark),
                contentDescription = "Logo",
                modifier = Modifier.size(60.dp)
            )

            Spacer(modifier = Modifier.width(10.dp))

            Text(
                text = "SparkMyAbility",
                fontSize = 24.sp
            )

        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Beauty Categories",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(10.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            items(categories) { category ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            navController.navigate(category.route)
                        }
                ) {

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Image(
                            painter = painterResource(category.image),
                            contentDescription = category.name,
                            modifier = Modifier.size(80.dp)
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(category.name)

                    }

                }

            }

        }

    }

}