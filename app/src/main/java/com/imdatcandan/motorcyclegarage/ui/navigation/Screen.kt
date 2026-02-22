package com.imdatcandan.motorcyclegarage.ui.navigation

sealed class Screen(val route: String) {
    object Dashboard : Screen("dashboard")
    object AddMotorcycle : Screen("add_motorcycle")
    object MotorcycleDetail : Screen("motorcycle_detail/{motorcycleId}") {
        fun createRoute(motorcycleId: Int) = "motorcycle_detail/$motorcycleId"
    }
}
