package com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.ui.screen.MainScreen
import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.ui.theme.Ruandermobilbelsovizsga20250801NagyDanielTheme
import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.viewModel.BicycleViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlin.getValue

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val viewModel: BicycleViewModel by viewModels()

        setContent {
            MainScreen(viewModel = viewModel)
        }
    }
}