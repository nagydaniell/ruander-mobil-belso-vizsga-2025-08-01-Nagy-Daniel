package com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.dto

data class BicycleDto (
    val id: Int = 0,
    val manufacturer: String,
    val model: String,
    val netPrize: String,
    val isActive: Boolean,
    val isDeleted: Boolean
)