package com.example.sparkmyability

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.sparkmyability.navigation.NavGraph
import com.example.sparkmyability.ui.theme.SparkMyAbilityTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            SparkMyAbilityTheme {

                NavGraph()

            }

        }

    }

}