package com.elazaroo.batterystats.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale

@Composable
fun BatteryLevelIndicator(
    level: Int,
    current: Float,
    status: String,
    modifier: Modifier = Modifier
) {
    val progress by animateFloatAsState(
        targetValue = level / 100f,
        animationSpec = tween(1000),
        label = "battery_progress"
    )

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .width(200.dp)
                .height(100.dp),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val batteryWidth = size.width * 0.8f
                val batteryHeight = size.height * 0.7f
                val batteryLeft = (size.width - batteryWidth) / 2
                val batteryTop = (size.height - batteryHeight) / 2

                // Terminal de la batería
                drawRoundRect(
                    color = Color.Gray,
                    topLeft = Offset(batteryLeft + batteryWidth, batteryTop + batteryHeight * 0.3f),
                    size = Size(size.width * 0.05f, batteryHeight * 0.4f),
                    cornerRadius = CornerRadius(4f, 4f)
                )

                // Borde de la batería
                drawRoundRect(
                    color = Color.Gray,
                    topLeft = Offset(batteryLeft, batteryTop),
                    size = Size(batteryWidth, batteryHeight),
                    cornerRadius = CornerRadius(8f, 8f),
                    style = Stroke(width = 4f)
                )

                // Relleno de la batería con gradiente
                val fillWidth = batteryWidth * progress - 8f
                if (fillWidth > 0) {
                    val colors = when {
                        level < 20 -> listOf(Color(0xFFEF5350), Color(0xFFE53935))
                        level < 50 -> listOf(Color(0xFFFFA726), Color(0xFFFB8C00))
                        else -> listOf(Color(0xFF66BB6A), Color(0xFF43A047))
                    }

                    drawRoundRect(
                        brush = Brush.horizontalGradient(colors),
                        topLeft = Offset(batteryLeft + 4f, batteryTop + 4f),
                        size = Size(fillWidth, batteryHeight - 8f),
                        cornerRadius = CornerRadius(4f, 4f)
                    )
                }
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "$level%",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = status,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.primary
        )

        if (kotlin.math.abs(current) >= 100) {
            Text(
                text = String.format(Locale.getDefault(), "%+.0f mA", current),
                fontSize = 14.sp,
                color = if (current > 0)
                    Color(0xFF66BB6A) // Verde para carga
                else
                    Color(0xFFFF9800), // Naranja para descarga
                fontWeight = FontWeight.Medium
            )
        }
    }
}

