package com.example.stockapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.*
import com.example.stockapp.navigation.NavRoutes
import com.example.stockapp.screens.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val navController = rememberNavController()

            NavHost(
                navController = navController,
                startDestination = NavRoutes.Stock.route
            ) {
                composable(NavRoutes.Stock.route) {
                    StockScreen(navController)
                }
                composable(NavRoutes.Agotado.route) {
                    AgotadoScreen()
                }
            }
        }
    }
}
