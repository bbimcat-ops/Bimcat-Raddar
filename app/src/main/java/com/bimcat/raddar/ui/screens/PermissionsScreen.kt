package com.bimcat.raddar.ui.screens

import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.bimcat.raddar.ui.theme.Mist
import com.bimcat.raddar.utils.PermissionUtils

@Composable
fun PermissionsScreen(
    onPermissionsGranted: () -> Unit
) {
    val context = LocalContext.current

    val permissions = PermissionUtils.blePermissions()

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { result ->
        val granted = result.values.all { it }
        if (granted) onPermissionsGranted()
    }

    val allGranted = permissions.all {
        ContextCompat.checkSelfPermission(context, it) == PackageManager.PERMISSION_GRANTED
    }

    LaunchedEffect(allGranted) {
        if (allGranted) onPermissionsGranted()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Permisos necesarios",
            style = MaterialTheme.typography.headlineMedium,
            color = Mist
        )

        Spacer(Modifier.height(12.dp))

        Text(
            "BIMCAT Raddar necesita Bluetooth y ubicación para detectar personas cercanas y ampliar el rango con GPS.",
            color = Color(0xB3F3F5F7)
        )

        Spacer(Modifier.height(24.dp))

        Button(onClick = { launcher.launch(permissions) }) {
            Text("Conceder permisos")
        }
    }
}

