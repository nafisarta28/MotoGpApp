package com.motogp.navigation

sealed class Screen(val route: String) {
    object Driver: Screen("driver")

    object Favorite: Screen("favorite")

    object Profile: Screen("profile")

    object DetailDriver: Screen("driver/{driverId}") {
        fun createRoute(driverId: Int) = "driver/$driverId"
    }

}