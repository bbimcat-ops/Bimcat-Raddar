package com.bimcat.raddar.ui.screens

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.bimcat.raddar.ui.theme.Mist
import com.bimcat.raddar.ui.viewmodel.BleViewModel
import kotlin.math.min

@Composable
fun RadarScreen(
    modifier: Modifier = Modifier
) {
    val vm: BleViewModel = viewModel()
    val devices by vm.devices.collectAsState()
    val scanningState by vm.scanning.collectAsState()
    val status by vm.status.collectAsState()

    var gpsEnabled by remember { mutableStateOf(false) } // por ahora UI only

    val infinite = rememberInfiniteTransition(label = "radar")
    val sweepAngle by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2600, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "sweep"
    )
    val pulse by infinite.animateFloat(
        initialValue = 0.25f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1400, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "pulse"
    )

    val bg = Brush.radialGradient(
        colors = listOf(Color(0xFF06131C), Color(0xFF03070A)),
        center = Offset.Unspecified
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(bg)
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            RadarHeader(
                scanning = scanningState,
                gpsEnabled = gpsEnabled,
                status = status,
                onToggleScan = {
                    if (scanningState) vm.stopScan() else vm.startScan()
                },
                onToggleGps = { gpsEnabled = !gpsEnabled }
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                StatCard(
                    modifier = Modifier.weight(1f),
                    title = "Cercanos",
                    value = if (scanningState) "${devices.size}" else "—",
                    subtitle = "BLE (0–10m)"
                )
                StatCard(
                    modifier = Modifier.weight(1f),
                    title = "Extendido",
                    value = if (gpsEnabled) "ON" else "OFF",
                    subtitle = "GPS (+10m)"
                )
            }

            EpicRadar(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                sweepAngle = if (scanningState) sweepAngle else 0f,
                pulse = if (scanningState) pulse else 0f,
                targetCount = devices.size,
                showTargets = scanningState
            )

            BottomActions(
                scanning = scanningState,
                gpsEnabled = gpsEnabled,
                onToggleScan = {
                    if (scanningState) vm.stopScan() else vm.startScan()
                },
                onToggleGps = { gpsEnabled = !gpsEnabled }
            )
        }
    }
}

@Composable
private fun RadarHeader(
    scanning: Boolean,
    gpsEnabled: Boolean,
    status: String,
    onToggleScan: () -> Unit,
    onToggleGps: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text(
                text = "Bimcat Raddar",
                style = MaterialTheme.typography.headlineMedium,
                color = Mist
            )
            Text(
                text = status,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xB3F3F5F7)
            )
        }

        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (gpsEnabled) Color(0xFF0E2D2E) else Color(0xFF121826)
            ),
            border = CardDefaults.outlinedCardBorder()
        ) {
            Text(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                text = if (gpsEnabled) "GPS ON" else "GPS OFF",
                color = Mist,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(Modifier.width(10.dp))

        Button(
            onClick = onToggleScan,
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (scanning) Color(0xFF162235) else Color(0xFF0B3C5D),
                contentColor = Mist
            )
        ) {
            Text(if (scanning) "Pausar" else "Escanear")
        }
    }
}

@Composable
private fun StatCard(
    modifier: Modifier,
    title: String,
    value: String,
    subtitle: String
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = Color(0xFF0B1220)),
        shape = RoundedCornerShape(18.dp),
        border = CardDefaults.outlinedCardBorder()
    ) {
        Column(Modifier.padding(14.dp)) {
            Text(title, color = Color(0xB3F3F5F7), style = MaterialTheme.typography.labelLarge)
            Spacer(Modifier.height(6.dp))
            Text(value, color = Mist, fontSize = 28.sp, fontWeight = FontWeight.ExtraBold)
            Spacer(Modifier.height(2.dp))
            Text(subtitle, color = Color(0x99334155), style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
private fun EpicRadar(
    modifier: Modifier,
    sweepAngle: Float,
    pulse: Float,
    targetCount: Int,
    showTargets: Boolean
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(26.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF050B12)),
        border = CardDefaults.outlinedCardBorder()
    ) {
        Box(Modifier.fillMaxSize()) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height
                val cx = w / 2f
                val cy = h / 2f
                val r = min(w, h) * 0.42f

                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(Color(0x331E9FB5), Color.Transparent),
                        center = Offset(cx, cy),
                        radius = r * 1.4f
                    ),
                    radius = r * 1.25f,
                    center = Offset(cx, cy)
                )

                val ringStroke = Stroke(
                    width = 2f,
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f)
                )
                for (i in 1..4) {
                    val rr = r * (i / 4f)
                    drawCircle(
                        color = Color(0x22334155),
                        radius = rr,
                        center = Offset(cx, cy),
                        style = ringStroke
                    )
                }

                drawLine(Color(0x22334155), Offset(cx - r, cy), Offset(cx + r, cy), strokeWidth = 2f)
                drawLine(Color(0x22334155), Offset(cx, cy - r), Offset(cx, cy + r), strokeWidth = 2f)

                if (pulse > 0f) {
                    drawCircle(
                        color = Color(0x221E9FB5),
                        radius = r * pulse,
                        center = Offset(cx, cy),
                        style = Stroke(width = 3f)
                    )
                }

                if (sweepAngle != 0f) {
                    val sweepSize = 36f
                    val start = sweepAngle - sweepSize / 2f
                    drawArc(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                Color(0x001E9FB5),
                                Color(0x6620E3FF),
                                Color(0x001E9FB5)
                            ),
                            center = Offset(cx, cy),
                            radius = r * 1.2f
                        ),
                        startAngle = start,
                        sweepAngle = sweepSize,
                        useCenter = true,
                        topLeft = Offset(cx - r, cy - r),
                        size = Size(r * 2f, r * 2f),
                        alpha = 0.9f
                    )
                }

                // “Targets” visuales simples (no calculamos posiciones reales todavía)
                if (showTargets && targetCount > 0) {
                    val maxDots = min(targetCount, 12)
                    for (i in 0 until maxDots) {
                        val angle = (i * (360f / maxDots)) * (Math.PI / 180.0)
                        val rr = r * (0.25f + (i % 4) * 0.15f)
                        val tx = (cx + (rr * kotlin.math.cos(angle))).toFloat()
                        val ty = (cy + (rr * kotlin.math.sin(angle))).toFloat()

                        drawCircle(color = Color(0x331F8A70), radius = 18f, center = Offset(tx, ty))
                        drawCircle(color = Color(0xFF1F8A70), radius = 6f, center = Offset(tx, ty))
                    }
                }

                drawCircle(color = Color(0xFF1E9FB5), radius = 6f, center = Offset(cx, cy))
                drawCircle(
                    color = Color(0x661E9FB5),
                    radius = 16f,
                    center = Offset(cx, cy),
                    style = Stroke(width = 3f)
                )
            }

            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = if (showTargets) "Radar Activo" else "Radar Pausado",
                    color = Mist,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "BLE para cercanos • GPS opcional para extendido",
                    color = Color(0xB3F3F5F7),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

@Composable
private fun BottomActions(
    scanning: Boolean,
    gpsEnabled: Boolean,
    onToggleScan: () -> Unit,
    onToggleGps: () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFF0B1220)),
        shape = RoundedCornerShape(22.dp),
        border = CardDefaults.outlinedCardBorder()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                modifier = Modifier
                    .weight(1f)
                    .wrapContentSize(),
                onClick = onToggleScan,
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (scanning) Color(0xFF1E9FB5) else Color(0xFF0B3C5D),
                    contentColor = Color.White
                )
            ) { Text(if (scanning) "DETENER" else "INICIAR") }

            OutlinedButton(
                modifier = Modifier
                    .weight(1f)
                    .wrapContentSize(),
                onClick = onToggleGps,
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Mist)
            ) { Text(if (gpsEnabled) "GPS ACTIVADO" else "GPS DESACTIVADO") }
        }
    }
}
