package com.example.stockapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.stockapp.navigation.NavRoutes

@Composable
fun StockScreen(navController: NavController) {

    var cantidadProducto by remember { mutableStateOf(5) }

    LaunchedEffect(cantidadProducto) {
        if (cantidadProducto == 0) {
            navController.navigate(NavRoutes.Agotado.route)
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(text = "Stock actual: $cantidadProducto")

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            if (cantidadProducto > 0) {
                cantidadProducto--
            }
        }) {
            Text("Vender Unidad")
        }
    }
}
