package com.elazaroo.batterystats.utils

import android.content.ContentValues
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import android.os.Environment
import android.provider.MediaStore
import android.util.Log
import com.elazaroo.batterystats.R
import com.elazaroo.batterystats.data.BatteryInfo
import com.elazaroo.batterystats.data.DeviceInfo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object PdfGenerator {

    private const val TAG = "PdfGenerator"
    private const val PAGE_WIDTH = 595 // A4 width in points
    private const val PAGE_HEIGHT = 842 // A4 height in points
    private const val MARGIN = 40f

    suspend fun generatePdfReport(
        context: Context,
        batteryInfo: BatteryInfo,
        deviceInfo: DeviceInfo
    ): Boolean = withContext(Dispatchers.IO) {
        try {
            Log.d(TAG, "Starting PDF generation...")

            val document = PdfDocument()
            val pageInfo = PdfDocument.PageInfo.Builder(PAGE_WIDTH, PAGE_HEIGHT, 1).create()
            val page = document.startPage(pageInfo)
            val canvas = page.canvas

            // Configurar paints
            val titlePaint = Paint().apply {
                color = Color.parseColor("#6200EE")
                textSize = 24f
                isFakeBoldText = true
                isAntiAlias = true
            }

            val headerPaint = Paint().apply {
                color = Color.BLACK
                textSize = 18f
                isFakeBoldText = true
                isAntiAlias = true
            }

            val textPaint = Paint().apply {
                color = Color.DKGRAY
                textSize = 14f
                isAntiAlias = true
            }

            val labelPaint = Paint().apply {
                color = Color.GRAY
                textSize = 12f
                isAntiAlias = true
            }

            val linePaint = Paint().apply {
                color = Color.LTGRAY
                strokeWidth = 1f
            }

            var yPosition = MARGIN + 30

            // Título
            canvas.drawText(context.getString(R.string.app_title), MARGIN, yPosition, titlePaint)
            yPosition += 10
            canvas.drawText(context.getString(R.string.app_subtitle), MARGIN, yPosition, labelPaint)
            yPosition += 40

            // Línea separadora
            canvas.drawLine(MARGIN, yPosition, PAGE_WIDTH - MARGIN, yPosition, linePaint)
            yPosition += 30

            // Nivel de batería
            canvas.drawText("${context.getString(R.string.info_status)}: ${batteryInfo.level}%", MARGIN, yPosition, headerPaint)
            yPosition += 25
            canvas.drawText("${batteryInfo.status} - ${batteryInfo.current.toInt()} mA", MARGIN, yPosition, textPaint)
            yPosition += 35

            // Mediciones en tiempo real
            canvas.drawText(context.getString(R.string.section_realtime_measurements), MARGIN, yPosition, headerPaint)
            yPosition += 25

            canvas.drawText("${context.getString(R.string.measurement_voltage)}: ${String.format("%.2f", batteryInfo.voltage)} ${context.getString(R.string.unit_volts)}", MARGIN, yPosition, textPaint)
            yPosition += 20

            canvas.drawText("${context.getString(R.string.measurement_temperature)}: ${String.format("%.1f", batteryInfo.temperature)} ${context.getString(R.string.unit_celsius)}", MARGIN, yPosition, textPaint)
            yPosition += 20

            canvas.drawText("${context.getString(R.string.measurement_current)}: ${String.format("%+.0f", batteryInfo.current)} ${context.getString(R.string.unit_milliamps)}", MARGIN, yPosition, textPaint)
            yPosition += 20

            canvas.drawText("${context.getString(R.string.measurement_power)}: ${String.format("%.2f", batteryInfo.power)} ${context.getString(R.string.unit_watts)}", MARGIN, yPosition, textPaint)
            yPosition += 20

            val speedLabel = if (batteryInfo.isCharging)
                context.getString(R.string.measurement_charge_speed)
            else
                context.getString(R.string.measurement_discharge_speed)
            canvas.drawText("$speedLabel: ${String.format("%.1f", batteryInfo.chargeSpeed)} ${context.getString(R.string.unit_percent_per_hour)}", MARGIN, yPosition, textPaint)
            yPosition += 20

            canvas.drawText("${context.getString(R.string.measurement_energy)}: ${String.format("%.2f", batteryInfo.energyCapacity)} ${context.getString(R.string.unit_watt_hours)}", MARGIN, yPosition, textPaint)
            yPosition += 35

            // Línea separadora
            canvas.drawLine(MARGIN, yPosition, PAGE_WIDTH - MARGIN, yPosition, linePaint)
            yPosition += 30

            // Información de la batería
            canvas.drawText(context.getString(R.string.section_battery_info), MARGIN, yPosition, headerPaint)
            yPosition += 25

            canvas.drawText("${context.getString(R.string.info_health)}: ${batteryInfo.health}", MARGIN, yPosition, textPaint)
            yPosition += 20

            canvas.drawText("${context.getString(R.string.info_technology)}: ${batteryInfo.technology}", MARGIN, yPosition, textPaint)
            yPosition += 20

            canvas.drawText("${context.getString(R.string.info_connection)}: ${batteryInfo.plugged}", MARGIN, yPosition, textPaint)
            yPosition += 20

            canvas.drawText("${context.getString(R.string.info_capacity)}: ${batteryInfo.capacity} mAh", MARGIN, yPosition, textPaint)
            yPosition += 20

            canvas.drawText("${context.getString(R.string.info_max_capacity)}: ${batteryInfo.maxCapacity} mAh", MARGIN, yPosition, textPaint)
            yPosition += 20

            canvas.drawText("${context.getString(R.string.info_battery_health)}: ${batteryInfo.healthPercentage}%", MARGIN, yPosition, textPaint)
            yPosition += 35

            if (batteryInfo.chargeTime != "--") {
                val timeLabel = if (batteryInfo.isCharging)
                    context.getString(R.string.time_estimate_charging, batteryInfo.chargeTime)
                else
                    context.getString(R.string.time_estimate_remaining, batteryInfo.chargeTime)
                canvas.drawText(timeLabel, MARGIN, yPosition, textPaint)
                yPosition += 35
            }

            // Línea separadora
            canvas.drawLine(MARGIN, yPosition, PAGE_WIDTH - MARGIN, yPosition, linePaint)
            yPosition += 30

            // Información del dispositivo
            canvas.drawText(context.getString(R.string.section_device_info), MARGIN, yPosition, headerPaint)
            yPosition += 25

            canvas.drawText("${context.getString(R.string.device_manufacturer)}: ${deviceInfo.manufacturer}", MARGIN, yPosition, textPaint)
            yPosition += 20

            canvas.drawText("${context.getString(R.string.device_model)}: ${deviceInfo.model}", MARGIN, yPosition, textPaint)
            yPosition += 20

            canvas.drawText("${context.getString(R.string.device_android)}: ${deviceInfo.androidVersion}", MARGIN, yPosition, textPaint)
            yPosition += 20

            canvas.drawText("${context.getString(R.string.device_sdk)}: ${deviceInfo.sdkVersion}", MARGIN, yPosition, textPaint)
            yPosition += 50

            // Footer
            canvas.drawLine(MARGIN, yPosition, PAGE_WIDTH - MARGIN, yPosition, linePaint)
            yPosition += 20

            canvas.drawText(context.getString(R.string.footer_made_by), MARGIN, yPosition, labelPaint)
            yPosition += 15
            canvas.drawText(context.getString(R.string.footer_linkedin), MARGIN, yPosition, labelPaint)

            document.finishPage(page)

            // Guardar el PDF
            val filename = "BatteryStats_${SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())}.pdf"

            val contentValues = ContentValues().apply {
                put(MediaStore.MediaColumns.DISPLAY_NAME, filename)
                put(MediaStore.MediaColumns.MIME_TYPE, "application/pdf")
                put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_DOCUMENTS + "/BatteryStats")
            }

            val uri = context.contentResolver.insert(
                MediaStore.Files.getContentUri("external"),
                contentValues
            )

            if (uri == null) {
                Log.e(TAG, "Failed to create MediaStore entry")
                document.close()
                return@withContext false
            }

            context.contentResolver.openOutputStream(uri)?.use { outputStream ->
                document.writeTo(outputStream)
            } ?: run {
                Log.e(TAG, "Failed to open output stream")
                document.close()
                return@withContext false
            }

            document.close()
            Log.d(TAG, "PDF saved successfully to $filename")

            true
        } catch (e: Exception) {
            Log.e(TAG, "Error generating PDF", e)
            e.printStackTrace()
            false
        }
    }
}

