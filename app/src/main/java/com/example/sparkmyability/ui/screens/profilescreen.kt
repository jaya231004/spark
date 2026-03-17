package com.example.sparkmyability.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sparkmyability.R

@Composable
fun ProfileScreen() {

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(40.dp))

        Image(
            painter = painterResource(R.drawable.spark),
            contentDescription = "Profile",
            modifier = Modifier.size(120.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text("SparkMyAbility User", fontSize = 22.sp)

        Spacer(modifier = Modifier.height(10.dp))

        Text("Beauty Lover 💄")

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {}) {
            Text("Edit Profile")
        }

    }

}