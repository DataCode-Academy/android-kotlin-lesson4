package com.example.androidkotlinlesson4.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.androidkotlinlesson4.screens.DetailsScreen
import com.example.androidkotlinlesson4.screens.HomeScreen
import com.example.androidkotlinlesson4.screens.ProfileScreen

/**
 * Navigation graph composable that defines all routes and navigation logic
 */
@Composable
fun NavigationGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        // Home Screen - the starting destination
        composable(route = Screen.Home.route) {
            HomeScreen(
                onNavigateToProfile = {
                    navController.navigate(Screen.Profile.route)
                },
                onNavigateToDetails = { itemId, itemName ->
                    navController.navigate(Screen.Details.createRoute(itemId, itemName))
                }
            )
        }

        // Profile Screen - simple navigation without arguments
        composable(route = Screen.Profile.route) {
            ProfileScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        // Details Screen - demonstrates passing multiple arguments
        composable(
            route = Screen.Details.route,
            arguments = listOf(
                navArgument("itemId") { type = NavType.IntType },
                navArgument("itemName") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val itemId = backStackEntry.arguments?.getInt("itemId") ?: 0
            val itemName = backStackEntry.arguments?.getString("itemName") ?: ""

            DetailsScreen(
                itemId = itemId,
                itemName = itemName,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}

