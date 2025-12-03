package com.elazaroo.batterystats.viewmodel

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.elazaroo.batterystats.R
import com.elazaroo.batterystats.data.BatteryInfo
import com.elazaroo.batterystats.data.DeviceInfo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class BatteryViewModel : ViewModel() {
    private val _batteryInfo = MutableStateFlow(BatteryInfo())
    val batteryInfo: StateFlow<BatteryInfo> = _batteryInfo.asStateFlow()

    private val _deviceInfo = MutableStateFlow(DeviceInfo())
    val deviceInfo: StateFlow<DeviceInfo> = _deviceInfo.asStateFlow()

    private var batteryReceiver: BroadcastReceiver? = null

    fun startBatteryMonitoring(context: Context) {
        batteryReceiver = object : BroadcastReceiver() {
            override fun onReceive(context: Context?, intent: Intent?) {
                intent?.let { updateBatteryInfo(context!!, it) }
            }
        }

        val filter = IntentFilter(Intent.ACTION_BATTERY_CHANGED)
        context.registerReceiver(batteryReceiver, filter)

        // Obtener información inicial
        val batteryStatus = context.registerReceiver(null, filter)
        batteryStatus?.let { updateBatteryInfo(context, it) }
    }

    fun stopBatteryMonitoring(context: Context) {
        batteryReceiver?.let { context.unregisterReceiver(it) }
    }

    private fun updateBatteryInfo(context: Context, intent: Intent) {
        viewModelScope.launch {
            val batteryManager = context.getSystemService(Context.BATTERY_SERVICE) as BatteryManager

            val level = intent.getIntExtra(BatteryManager.EXTRA_LEVEL, -1)
            val scale = intent.getIntExtra(BatteryManager.EXTRA_SCALE, -1)
            val batteryPct = (level * 100 / scale.toFloat()).toInt()

            val voltage = intent.getIntExtra(BatteryManager.EXTRA_VOLTAGE, -1) / 1000f
            val temperature = intent.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, -1) / 10f

            val status = intent.getIntExtra(BatteryManager.EXTRA_STATUS, -1)

            // Obtener corriente cruda y normalizar el signo según el estado
            val current = try {
                val rawCurrent = batteryManager.getIntProperty(BatteryManager.BATTERY_PROPERTY_CURRENT_NOW) / 1000f

                // Normalizar el signo según el estado de carga
                // Cargando = POSITIVO, Descargando = NEGATIVO
                when (status) {
                    BatteryManager.BATTERY_STATUS_CHARGING -> kotlin.math.abs(rawCurrent)
                    BatteryManager.BATTERY_STATUS_DISCHARGING -> -kotlin.math.abs(rawCurrent)
                    BatteryManager.BATTERY_STATUS_FULL -> 0f
                    else -> rawCurrent // Mantener valor original para estados desconocidos
                }
            } catch (e: Exception) {
                0f
            }

            val chargeCounter = try {
                batteryManager.getIntProperty(BatteryManager.BATTERY_PROPERTY_CHARGE_COUNTER) / 1000
            } catch (e: Exception) {
                0
            }

            // Obtener capacidad máxima en mAh usando diferentes métodos
            val capacity = try {
                // Método 1: Intentar obtener la capacidad de energía en nWh y convertir
                val energyCounter = batteryManager.getIntProperty(BatteryManager.BATTERY_PROPERTY_ENERGY_COUNTER)
                if (energyCounter > 0) {
                    // Convertir de nWh a mAh (aproximado: divide por voltage en V * 1000)
                    // Como aproximación simple, dividimos por 1000 y luego ajustamos por voltaje promedio
                    val capacityFromEnergy = (energyCounter / voltage / 1000).toInt()
                    if (capacityFromEnergy > 100) capacityFromEnergy else chargeCounter
                } else {
                    chargeCounter
                }
            } catch (e: Exception) {
                // Método 2: Usar chargeCounter directamente que ya está en mAh
                if (chargeCounter > 100) {
                    chargeCounter
                } else {
                    // Método 3: Estimar basándonos en el porcentaje actual
                    if (batteryPct > 0 && chargeCounter > 0) {
                        (chargeCounter * 100 / batteryPct)
                    } else {
                        0
                    }
                }
            }

            // Obtener capacidad máxima de diseño en mAh
            val maxCapacity = try {
                // Intentar obtener la capacidad de diseño de la batería
                // Si el chargeCounter está disponible y es válido, lo usamos
                if (batteryPct > 0 && chargeCounter > 0) {
                    // Estimar capacidad máxima basándonos en carga actual y porcentaje
                    (chargeCounter * 100 / batteryPct)
                } else if (capacity > 0) {
                    capacity
                } else {
                    0
                }
            } catch (e: Exception) {
                capacity
            }

            val statusString = when (status) {
                BatteryManager.BATTERY_STATUS_CHARGING -> context.getString(R.string.status_charging)
                BatteryManager.BATTERY_STATUS_DISCHARGING -> context.getString(R.string.status_discharging)
                BatteryManager.BATTERY_STATUS_FULL -> context.getString(R.string.status_full)
                BatteryManager.BATTERY_STATUS_NOT_CHARGING -> context.getString(R.string.status_not_charging)
                else -> context.getString(R.string.status_unknown)
            }

            val health = intent.getIntExtra(BatteryManager.EXTRA_HEALTH, -1)
            val healthString = when (health) {
                BatteryManager.BATTERY_HEALTH_GOOD -> context.getString(R.string.health_good)
                BatteryManager.BATTERY_HEALTH_OVERHEAT -> context.getString(R.string.health_overheat)
                BatteryManager.BATTERY_HEALTH_DEAD -> context.getString(R.string.health_dead)
                BatteryManager.BATTERY_HEALTH_OVER_VOLTAGE -> context.getString(R.string.health_over_voltage)
                BatteryManager.BATTERY_HEALTH_COLD -> context.getString(R.string.health_cold)
                else -> context.getString(R.string.health_unknown)
            }

            val plugged = intent.getIntExtra(BatteryManager.EXTRA_PLUGGED, -1)
            val pluggedString = when (plugged) {
                BatteryManager.BATTERY_PLUGGED_AC -> context.getString(R.string.plugged_ac)
                BatteryManager.BATTERY_PLUGGED_USB -> context.getString(R.string.plugged_usb)
                BatteryManager.BATTERY_PLUGGED_WIRELESS -> context.getString(R.string.plugged_wireless)
                else -> context.getString(R.string.plugged_unplugged)
            }

            val technology = intent.getStringExtra(BatteryManager.EXTRA_TECHNOLOGY)
                ?: context.getString(R.string.tech_unknown)

            val isCharging = status == BatteryManager.BATTERY_STATUS_CHARGING ||
                    status == BatteryManager.BATTERY_STATUS_FULL

            // Calcular tiempo estimado según el estado
            val chargeTime = when {
                // Si está completo, no mostrar tiempo
                status == BatteryManager.BATTERY_STATUS_FULL -> "--"

                // Si está cargando y hay corriente de carga positiva
                isCharging && current > 100 -> {
                    val remainingCapacity = (100 - batteryPct) * maxCapacity / 100f
                    val hours = (remainingCapacity / current).toInt()
                    val minutes = ((remainingCapacity / current - hours) * 60).toInt().coerceIn(0, 59)
                    context.getString(R.string.time_format, hours, minutes)
                }

                // Si está descargando y hay corriente negativa
                !isCharging && current < -100 -> {
                    val remainingCapacity = batteryPct * maxCapacity / 100f
                    val hours = (remainingCapacity / kotlin.math.abs(current)).toInt()
                    val minutes = ((remainingCapacity / kotlin.math.abs(current) - hours) * 60).toInt().coerceIn(0, 59)
                    context.getString(R.string.time_format, hours, minutes)
                }

                // Si la corriente es muy baja o no se puede calcular
                else -> "--"
            }

            val power = voltage * kotlin.math.abs(current) / 1000

            // Calcular salud de la batería en porcentaje
            val healthPercentage = if (maxCapacity > 0 && capacity > 0) {
                ((capacity.toFloat() / maxCapacity.toFloat()) * 100).toInt().coerceIn(0, 100)
            } else {
                100 // Si no podemos calcular, asumimos 100%
            }

            // Calcular velocidad de carga/descarga en %/h
            // Solo calcular si hay corriente significativa (> 100mA)
            val chargeSpeed = when {
                kotlin.math.abs(current) < 100 -> 0f  // Corriente muy baja, no calcular
                maxCapacity <= 0 -> 0f  // No podemos calcular sin capacidad
                else -> {
                    // Convertir mA a porcentaje por hora
                    // Formula: (corriente en mA / capacidad en mAh) * 100 = %/h
                    (kotlin.math.abs(current) / maxCapacity.toFloat()) * 100
                }
            }

            // Calcular capacidad energética en Wh (Watt-hora)
            val energyCapacity = if (capacity > 0 && voltage > 0) {
                (capacity * voltage) / 1000f // mAh * V / 1000 = Wh
            } else {
                0f
            }

            _batteryInfo.value = BatteryInfo(
                level = batteryPct,
                voltage = voltage,
                temperature = temperature,
                current = current,
                capacity = capacity,
                maxCapacity = maxCapacity,
                healthPercentage = healthPercentage,
                chargeSpeed = chargeSpeed,
                energyCapacity = energyCapacity,
                health = healthString,
                status = statusString,
                plugged = pluggedString,
                technology = technology,
                isCharging = isCharging,
                chargeTime = chargeTime,
                power = power
            )
        }
    }
}

