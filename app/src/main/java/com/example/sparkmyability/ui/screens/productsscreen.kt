package com.example.sparkmyability.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.sparkmyability.R

data class Product(
    val name: String,
    val image: Int
)

@Composable
fun ProductScreen() {

    val products = listOf(
        Product("Lipstick", R.drawable.lipstick),
        Product("Skin Care", R.drawable.skincare),
        Product("Hair Oil", R.drawable.hairoil),
        Product("Makeup Kit", R.drawable.makeupkit)
    )

    LazyColumn {

        items(products) { product ->

            Card(
                modifier = Modifier
                    .padding(10.dp)
                    .fillMaxWidth()
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Image(
                        painter = painterResource(product.image),
                        contentDescription = product.name,
                        modifier = Modifier.height(150.dp)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = product.name,
                        style = MaterialTheme.typography.titleMedium
                    )

                }

            }

        }

    }

}