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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale

@Composable
fun GaugeChart(
    value: Float,
    maxValue: Float,
    label: String,
    unit: String,
    modifier: Modifier = Modifier,
    minValue: Float = 0f,
    lowThreshold: Float = 0.33f,
    mediumThreshold: Float = 0.66f,
    showSign: Boolean = false,
    originalValue: Float = value
) {
    val progress by animateFloatAsState(
        targetValue = ((value - minValue) / (maxValue - minValue)).coerceIn(0f, 1f),
        animationSpec = tween(1000),
        label = "gauge_progress"
    )

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(120.dp)
                .padding(8.dp),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val canvasSize = size.minDimension
                val radius = canvasSize / 2 - 20f
                val strokeWidth = 16f
                val startAngle = 135f
                val sweepAngle = 270f

                // Arco de fondo
                drawArc(
                    color = Color.Gray.copy(alpha = 0.2f),
                    startAngle = startAngle,
                    sweepAngle = sweepAngle,
                    useCenter = false,
                    topLeft = Offset(
                        (canvasSize - radius * 2) / 2,
                        (canvasSize - radius * 2) / 2
                    ),
                    size = Size(radius * 2, radius * 2),
                    style = Stroke(strokeWidth, cap = StrokeCap.Round)
                )

                // Arco de progreso con colores según el valor
                val color = when {
                    progress < lowThreshold -> Color(0xFFEF5350) // Rojo
                    progress < mediumThreshold -> Color(0xFFFFA726) // Naranja
                    else -> Color(0xFF66BB6A) // Verde
                }

                drawArc(
                    color = color,
                    startAngle = startAngle,
                    sweepAngle = sweepAngle * progress,
                    useCenter = false,
                    topLeft = Offset(
                        (canvasSize - radius * 2) / 2,
                        (canvasSize - radius * 2) / 2
                    ),
                    size = Size(radius * 2, radius * 2),
                    style = Stroke(strokeWidth, cap = StrokeCap.Round)
                )

                // Punto central indicador
                drawCircle(
                    color = color,
                    radius = 8f,
                    center = center
                )
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = if (showSign) {
                        String.format(Locale.getDefault(), "%+.1f", originalValue)
                    } else {
                        String.format(Locale.getDefault(), "%.1f", value)
                    },
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = unit,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Text(
            text = label,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

