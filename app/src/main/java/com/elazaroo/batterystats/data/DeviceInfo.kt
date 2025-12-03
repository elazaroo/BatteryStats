package com.elazaroo.batterystats.data

data class DeviceInfo(
    val manufacturer: String = android.os.Build.MANUFACTURER,
    val model: String = android.os.Build.MODEL,
    val androidVersion: String = android.os.Build.VERSION.RELEASE,
    val sdkVersion: Int = android.os.Build.VERSION.SDK_INT
)

