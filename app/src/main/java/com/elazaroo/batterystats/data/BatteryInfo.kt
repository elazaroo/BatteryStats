package com.elazaroo.batterystats.data

data class BatteryInfo(
    val level: Int = 0,
    val voltage: Float = 0f,
    val temperature: Float = 0f,
    val current: Float = 0f,
    val capacity: Int = 0,
    val maxCapacity: Int = 0,
    val healthPercentage: Int = 0,
    val chargeSpeed: Float = 0f,
    val energyCapacity: Float = 0f,
    val health: String = "Desconocido",
    val status: String = "Desconocido",
    val plugged: String = "Desconectado",
    val technology: String = "Desconocido",
    val isCharging: Boolean = false,
    val chargeTime: String = "--",
    val power: Float = 0f
)

