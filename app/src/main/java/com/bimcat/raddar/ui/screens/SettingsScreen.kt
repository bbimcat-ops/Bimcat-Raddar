package com.bimcat.raddar.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.bimcat.raddar.ui.theme.Mist

@Composable
fun SettingsScreen() {
    Column(Modifier.fillMaxSize().padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("Ajustes", style = MaterialTheme.typography.headlineMedium, color = Mist)
        Text("Permisos BLE/GPS, privacidad, cuenta, etc.", color = Color(0xB3F3F5F7))
    }
}

