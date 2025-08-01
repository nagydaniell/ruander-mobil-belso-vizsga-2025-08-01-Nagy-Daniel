package com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(
    tableName = "bicycles"
)

data class Bicycle (
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val manufacturer: String,
    val model: String,
    val netPrize: String,
    val isActive: Boolean,
    val isDeleted: Boolean,
)