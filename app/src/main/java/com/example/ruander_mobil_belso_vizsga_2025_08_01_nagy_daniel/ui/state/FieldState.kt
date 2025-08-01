package com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.ui.state

data class FieldState<T>(
    val value: T,
    val error: String? = null,
    val touched: Boolean = false
)