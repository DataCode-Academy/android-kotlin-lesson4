package com.example.androidkotlinlesson4.navigation

/**
 * Sealed class representing all navigation routes in the app
 */
sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Profile : Screen("profile")
    object Details : Screen("details/{itemId}/{itemName}") {
        fun createRoute(itemId: Int, itemName: String) = "details/$itemId/$itemName"
    }
}

