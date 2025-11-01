package com.example.tour.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.example.tour.screens.CategoriesScreen
import com.example.tour.screens.DetailScreen
import com.example.tour.screens.HomeScreen
import com.example.tour.screens.ListScreen


fun NavGraphBuilder.TourNavGraph(navController: NavHostController) {
    navigation(
        startDestination = Routes.HOME,
        route = "root"
    ) {
        // Home Screen
        composable(Routes.HOME) {
            HomeScreen(
                onExploreClick = {
                    navController.navigate(Routes.CATEGORIES)
                }
            )
        }
        // Categories Screen
        composable(Routes.CATEGORIES) {
            CategoriesScreen(
                onCategorySelected = { category ->
                    navController.navigate(Routes.buildListRoute(category.name))
                },
                onBackClick = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.HOME) { inclusive = true } // Clear entire navigation stack
                    }
                }
            )
        }

        // List Screen
        composable(
            route = Routes.LIST,
            arguments = listOf(
                navArgument(Routes.CATEGORY_PARAM) {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            val category = backStackEntry.arguments?.getString(Routes.CATEGORY_PARAM) ?: ""
            ListScreen(
                category = category,
                onLocationSelected = { locationId ->
                    navController.navigate(Routes.buildDetailRoute(locationId))
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        // Detail Screen
        composable(
            route = Routes.DETAIL,
            arguments = listOf(
                navArgument(Routes.LOCATION_ID_PARAM) {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val locationId = backStackEntry.arguments?.getInt(Routes.LOCATION_ID_PARAM) ?: 0
            DetailScreen(
                locationId = locationId,
                onBackClick = {
                    navController.popBackStack()
                },
                onHomeClick = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.HOME) { inclusive = true } // Clear entire stack when going home
                    }
                }
            )
        }
    }
}