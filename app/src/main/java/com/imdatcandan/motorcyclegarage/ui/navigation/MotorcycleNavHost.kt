package com.imdatcandan.motorcyclegarage.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.imdatcandan.motorcyclegarage.ui.add.AddMotorcycleScreen
import com.imdatcandan.motorcyclegarage.ui.dashboard.DashboardScreen
import com.imdatcandan.motorcyclegarage.ui.detail.MotorcycleDetailScreen

@Composable
fun MotorcycleNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Dashboard.route
    ) {
        composable(Screen.Dashboard.route) {
            DashboardScreen(
                onAddMotorcycleClick = {
                    navController.navigate(Screen.AddMotorcycle.route)
                },
                onMotorcycleClick = { id ->
                    navController.navigate(Screen.MotorcycleDetail.createRoute(id))
                }
            )
        }
        composable(Screen.AddMotorcycle.route) {
            AddMotorcycleScreen(
                onBackClick = { navController.popBackStack() },
                onSaveSuccess = { navController.popBackStack() }
            )
        }
        composable(
            route = Screen.MotorcycleDetail.route,
            arguments = listOf(navArgument("motorcycleId") { type = NavType.StringType })
        ) {
            MotorcycleDetailScreen(
                onBackClick = { navController.popBackStack() },
                onDeleteSuccess = { navController.popBackStack() },
                onMotorcycleClick = { id ->
                    navController.navigate(Screen.MotorcycleDetail.createRoute(id)) {
                        popUpTo(Screen.Dashboard.route)
                    }
                }
            )
        }
    }
}
