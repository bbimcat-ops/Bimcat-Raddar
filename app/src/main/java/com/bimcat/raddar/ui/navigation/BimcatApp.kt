package com.bimcat.raddar.ui.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.rememberNavController

@Composable
fun BimcatApp() {
    val navController = rememberNavController()

    val bg = Brush.radialGradient(
        colors = listOf(Color(0xFF06131C), Color(0xFF03070A))
    )

    Scaffold(
        bottomBar = { BimcatBottomBar(navController = navController) }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(bg)
                .padding(padding)
        ) {
            AppNavHost(navController = navController, modifier = Modifier.fillMaxSize())
        }
    }
}

