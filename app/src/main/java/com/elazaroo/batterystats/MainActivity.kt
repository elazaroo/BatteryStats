package com.elazaroo.batterystats

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import com.elazaroo.batterystats.ui.screens.BatteryStatsScreen
import com.elazaroo.batterystats.ui.theme.BatteryStatsTheme
import com.elazaroo.batterystats.viewmodel.BatteryViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: BatteryViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        viewModel.startBatteryMonitoring(this)

        setContent {
            BatteryStatsTheme {
                BatteryStatsScreen(
                    viewModel = viewModel,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        viewModel.stopBatteryMonitoring(this)
    }
}