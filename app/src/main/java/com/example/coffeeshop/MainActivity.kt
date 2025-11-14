package com.example.coffeeshop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.example.coffeeshop.presentation.navigation.NavGraph
import com.example.coffeeshop.presentation.ui.theme.CoffeeShopTheme
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            CoffeeShopTheme {

                val navController = rememberNavController()
                NavGraph(
                    navController = navController
                )

            }
        }
    }
}

