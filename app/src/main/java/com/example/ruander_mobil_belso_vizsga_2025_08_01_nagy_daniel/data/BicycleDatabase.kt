package com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.model.Bicycle

@Database(
    entities = [Bicycle::class],
    version = 1,
    exportSchema = false
)

abstract class BicycleDatabase : RoomDatabase() {
    abstract fun bicycleDao(): BicycleDao
}