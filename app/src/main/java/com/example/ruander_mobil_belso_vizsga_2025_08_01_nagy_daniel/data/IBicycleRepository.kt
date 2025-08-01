package com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.data

import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.dto.BicycleDto
import kotlinx.coroutines.flow.Flow

interface IBicycleRepository {
    fun getAllBicycles(): Flow<List<BicycleDto>>
    suspend fun insertBicycle(bicycle: BicycleDto)
    suspend fun updateBicycle(bicycle: BicycleDto)
    suspend fun deleteBicycle(bicycle: BicycleDto)
    suspend fun getBicycleById(id: Int): BicycleDto?
    suspend fun populateDefaultsIfNeeded()
}