package com.bimcat.raddar.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.bimcat.raddar.ui.screens.NearbyScreen
import com.bimcat.raddar.ui.screens.ProfileScreen
import com.bimcat.raddar.ui.screens.RadarScreen
import com.bimcat.raddar.ui.screens.SettingsScreen

@Composable
fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Destinations.Radar.route,
        modifier = modifier
    ) {
        composable(Destinations.Radar.route) { RadarScreen() }
        composable(Destinations.Nearby.route) { NearbyScreen() }
        composable(Destinations.Profile.route) { ProfileScreen() }
        composable(Destinations.Settings.route) { SettingsScreen() }
    }
}

