package com.bimcat.raddar.ui.navigation

sealed class Destinations(val route: String) {
    data object Permissions : Destinations("permissions")
    data object Radar : Destinations("radar")
    data object Nearby : Destinations("nearby")
    data object Profile : Destinations("profile")
    data object Settings : Destinations("settings")
}
