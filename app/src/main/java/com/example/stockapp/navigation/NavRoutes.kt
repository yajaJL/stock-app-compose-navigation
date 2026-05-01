package com.example.stockapp.navigation

sealed class NavRoutes(val route: String) {
    object Stock : NavRoutes("stock_screen")
    object Agotado : NavRoutes("agotado_screen")
}
