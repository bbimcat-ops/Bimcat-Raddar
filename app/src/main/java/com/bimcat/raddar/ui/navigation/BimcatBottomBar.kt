package com.bimcat.raddar.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.bimcat.raddar.ui.theme.Mist

private data class NavItem(
    val route: String,
    val label: String,
    val icon: @Composable () -> Unit
)

@Composable
fun BimcatBottomBar(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val items = listOf(
        NavItem(Destinations.Radar.route, "Radar") {
            Icon(Icons.Filled.Home, contentDescription = null)
        },
        NavItem(Destinations.Nearby.route, "Cerca") {
            Icon(Icons.Filled.List, contentDescription = null)
        },
        NavItem(Destinations.Profile.route, "Perfil") {
            Icon(Icons.Filled.Person, contentDescription = null)
        },
        NavItem(Destinations.Settings.route, "Ajustes") {
            Icon(Icons.Filled.Settings, contentDescription = null)
        }
    )

    NavigationBar(
        modifier = modifier.padding(10.dp),
        containerColor = Color(0xFF0B1220),
        tonalElevation = 6.dp
    ) {
        items.forEach { item ->
            val selected = currentRoute == item.route

            NavigationBarItem(
                selected = selected,
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = item.icon,
                label = { Text(item.label) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color(0xFF1E9FB5),
                    selectedTextColor = Mist,
                    unselectedIconColor = Color(0xFF64748B),
                    unselectedTextColor = Color(0xFF94A3B8),
                    indicatorColor = Color(0x221E9FB5)
                )
            )
        }
    }
}
