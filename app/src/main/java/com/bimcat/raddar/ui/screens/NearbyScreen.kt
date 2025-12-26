package com.bimcat.raddar.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.bimcat.raddar.ui.theme.Mist
import com.bimcat.raddar.ui.viewmodel.BleViewModel

@Composable
fun NearbyScreen() {
    val vm: BleViewModel = viewModel()
    val devices by vm.devices.collectAsState()
    val scanning by vm.scanning.collectAsState()
    val status by vm.status.collectAsState()

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Cercanos (BLE)", style = MaterialTheme.typography.headlineMedium, color = Mist)
        Text(status, color = Color(0xB3F3F5F7))

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Button(onClick = { if (scanning) vm.stopScan() else vm.startScan() }) {
                Text(if (scanning) "Detener" else "Iniciar")
            }
            OutlinedButton(onClick = { vm.clear() }) {
                Text("Limpiar")
            }
        }

        Divider(color = Color(0x22334155))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(devices, key = { it.address }) { d ->
                Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF0B1220))) {
                    Column(Modifier.padding(14.dp)) {
                        Text(d.name ?: "Dispositivo desconocido", color = Mist, style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(4.dp))
                        Text("MAC: ${d.address}", color = Color(0xB3F3F5F7))
                        Text("RSSI: ${d.rssi}", color = Color(0xB3F3F5F7))
                    }
                }
            }
        }
    }
}
