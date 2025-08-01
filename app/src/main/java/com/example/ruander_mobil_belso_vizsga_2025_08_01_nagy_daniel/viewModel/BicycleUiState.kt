package com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.viewModel

import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.dto.BicycleDto

data class BicycleUiState (
    val bicycles: List<BicycleDto> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)