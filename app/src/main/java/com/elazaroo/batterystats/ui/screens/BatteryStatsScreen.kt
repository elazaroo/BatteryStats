package com.elazaroo.batterystats.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.elazaroo.batterystats.R
import com.elazaroo.batterystats.ui.components.BatteryLevelIndicator
import com.elazaroo.batterystats.ui.components.GaugeChart
import com.elazaroo.batterystats.ui.components.InfoCard
import com.elazaroo.batterystats.ui.components.StatCard
import com.elazaroo.batterystats.utils.PdfGenerator
import com.elazaroo.batterystats.viewmodel.BatteryViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BatteryStatsScreen(
    viewModel: BatteryViewModel,
    modifier: Modifier = Modifier
) {
    val batteryInfo by viewModel.batteryInfo.collectAsState()
    val deviceInfo by viewModel.deviceInfo.collectAsState()
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var isExporting by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = stringResource(R.string.app_title),
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = stringResource(R.string.app_subtitle),
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .background(MaterialTheme.colorScheme.background)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Indicador principal de batería
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    BatteryLevelIndicator(
                        level = batteryInfo.level,
                        current = batteryInfo.current,
                        status = batteryInfo.status
                    )

                    if (batteryInfo.chargeTime != "--") {
                        Spacer(modifier = Modifier.height(16.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Info,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = stringResource(
                                    if (batteryInfo.isCharging)
                                        R.string.time_estimate_charging
                                    else
                                        R.string.time_estimate_remaining,
                                    batteryInfo.chargeTime
                                ),
                                fontSize = 14.sp,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Medidores tipo gauge
            Text(
                text = stringResource(R.string.section_realtime_measurements),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.align(Alignment.Start)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                GaugeChart(
                    value = batteryInfo.voltage,
                    maxValue = 5f,
                    minValue = 3f,
                    label = stringResource(R.string.measurement_voltage),
                    unit = stringResource(R.string.unit_volts),
                    modifier = Modifier.weight(1f)
                )

                GaugeChart(
                    value = batteryInfo.temperature,
                    maxValue = 50f,
                    minValue = 20f,
                    label = stringResource(R.string.measurement_temperature),
                    unit = stringResource(R.string.unit_celsius),
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                GaugeChart(
                    value = kotlin.math.abs(batteryInfo.current),
                    maxValue = 3000f,
                    label = stringResource(R.string.measurement_current),
                    unit = stringResource(R.string.unit_milliamps),
                    modifier = Modifier.weight(1f),
                    showSign = true,
                    originalValue = batteryInfo.current
                )

                GaugeChart(
                    value = batteryInfo.power,
                    maxValue = 15f,
                    label = stringResource(R.string.measurement_power),
                    unit = stringResource(R.string.unit_watts),
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                GaugeChart(
                    value = batteryInfo.chargeSpeed,
                    maxValue = 50f,
                    label = stringResource(
                        if (batteryInfo.isCharging)
                            R.string.measurement_charge_speed
                        else
                            R.string.measurement_discharge_speed
                    ),
                    unit = stringResource(R.string.unit_percent_per_hour),
                    modifier = Modifier.weight(1f)
                )

                GaugeChart(
                    value = batteryInfo.energyCapacity,
                    maxValue = 25f,
                    label = stringResource(R.string.measurement_energy),
                    unit = stringResource(R.string.unit_watt_hours),
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Información de la batería
            Text(
                text = stringResource(R.string.section_battery_info),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.align(Alignment.Start)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                InfoCard(
                    title = stringResource(R.string.info_health),
                    value = batteryInfo.health,
                    modifier = Modifier.weight(1f),
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Favorite,
                            contentDescription = null,
                            tint = Color(0xFFEF5350),
                            modifier = Modifier.size(32.dp)
                        )
                    }
                )

                InfoCard(
                    title = stringResource(R.string.info_technology),
                    value = batteryInfo.technology,
                    modifier = Modifier.weight(1f),
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                InfoCard(
                    title = stringResource(R.string.info_connection),
                    value = batteryInfo.plugged,
                    modifier = Modifier.weight(1f),
                    icon = {
                        Icon(
                            imageVector = if (batteryInfo.isCharging)
                                Icons.Default.Check
                            else
                                Icons.Default.Info,
                            contentDescription = null,
                            tint = if (batteryInfo.isCharging)
                                Color(0xFF66BB6A)
                            else
                                Color.Gray,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                )

                InfoCard(
                    title = stringResource(R.string.info_status),
                    value = batteryInfo.status,
                    modifier = Modifier.weight(1f),
                    icon = {
                        Icon(
                            imageVector = when {
                                batteryInfo.isCharging -> Icons.Default.Check
                                batteryInfo.status == "Full" ||
                                batteryInfo.status == "Completa" ||
                                batteryInfo.status == "Beteta" -> Icons.Default.Check
                                else -> Icons.Default.Info
                            },
                            contentDescription = null,
                            tint = when {
                                batteryInfo.isCharging -> Color(0xFF66BB6A)
                                batteryInfo.status == "Full" ||
                                batteryInfo.status == "Completa" ||
                                batteryInfo.status == "Beteta" -> Color(0xFF66BB6A)
                                else -> Color(0xFFFF9800)
                            },
                            modifier = Modifier.size(32.dp)
                        )
                    }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                InfoCard(
                    title = stringResource(R.string.info_capacity),
                    value = "${batteryInfo.capacity} mAh",
                    modifier = Modifier.weight(1f),
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = Color(0xFF66BB6A),
                            modifier = Modifier.size(32.dp)
                        )
                    }
                )

                InfoCard(
                    title = stringResource(R.string.info_max_capacity),
                    value = "${batteryInfo.maxCapacity} mAh",
                    modifier = Modifier.weight(1f),
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = Color(0xFFFF9800),
                            modifier = Modifier.size(32.dp)
                        )
                    }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Tarjeta de salud de batería en porcentaje (ancho completo)
            InfoCard(
                title = stringResource(R.string.info_battery_health),
                value = "${batteryInfo.healthPercentage}%",
                modifier = Modifier.fillMaxWidth(),
                icon = {
                    Icon(
                        imageVector = Icons.Default.Favorite,
                        contentDescription = null,
                        tint = when {
                            batteryInfo.healthPercentage >= 90 -> Color(0xFF66BB6A)
                            batteryInfo.healthPercentage >= 70 -> Color(0xFFFF9800)
                            else -> Color(0xFFEF5350)
                        },
                        modifier = Modifier.size(32.dp)
                    )
                }
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Información del dispositivo
            Text(
                text = stringResource(R.string.section_device_info),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.align(Alignment.Start)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard(
                    title = stringResource(R.string.device_manufacturer),
                    value = deviceInfo.manufacturer,
                    subtitle = stringResource(R.string.device_manufacturer_subtitle)
                )

                StatCard(
                    title = stringResource(R.string.device_model),
                    value = deviceInfo.model,
                    subtitle = stringResource(R.string.device_model_subtitle)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatCard(
                        title = stringResource(R.string.device_android),
                        value = deviceInfo.androidVersion,
                        subtitle = stringResource(R.string.device_android_subtitle),
                        modifier = Modifier.weight(1f)
                    )

                    StatCard(
                        title = stringResource(R.string.device_sdk),
                        value = deviceInfo.sdkVersion.toString(),
                        subtitle = stringResource(R.string.device_sdk_subtitle),
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Botón de generar PDF
            Button(
                onClick = {
                    scope.launch {
                        isExporting = true
                        try {
                            android.util.Log.d("BatteryStats", "Generating PDF report...")

                            val success = PdfGenerator.generatePdfReport(
                                context = context,
                                batteryInfo = batteryInfo,
                                deviceInfo = deviceInfo
                            )

                            Toast.makeText(
                                context,
                                if (success)
                                    context.getString(R.string.export_success)
                                else
                                    context.getString(R.string.export_error),
                                Toast.LENGTH_LONG
                            ).show()
                        } catch (e: Exception) {
                            android.util.Log.e("BatteryStats", "PDF generation error", e)
                            Toast.makeText(
                                context,
                                "${context.getString(R.string.export_error)}: ${e.message}",
                                Toast.LENGTH_LONG
                            ).show()
                        } finally {
                            isExporting = false
                        }
                    }
                },
                enabled = !isExporting,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                ),
                shape = RoundedCornerShape(16.dp)
            ) {
                if (isExporting) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = stringResource(R.string.generating_pdf),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                } else {
                    Icon(
                        imageVector = Icons.Default.Share,
                        contentDescription = null,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = stringResource(R.string.export_button),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Footer
            Text(
                text = stringResource(R.string.footer_free_version),
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }
    }
}

