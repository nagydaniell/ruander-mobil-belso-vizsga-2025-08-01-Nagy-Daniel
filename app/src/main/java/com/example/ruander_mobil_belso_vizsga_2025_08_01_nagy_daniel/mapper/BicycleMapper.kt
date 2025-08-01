package com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.mapper

import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.dto.BicycleDto
import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.model.Bicycle

fun Bicycle.toDto(): BicycleDto{
    return BicycleDto(
        id = this.id,
        manufacturer = this.manufacturer,
        model = this.model,
        netPrize = this.netPrize,
        isActive = this.isActive,
        isDeleted = this.isDeleted
    )
}

fun BicycleDto.toEntity(): Bicycle{
    return Bicycle(
        id = this.id,
        manufacturer = this.manufacturer,
        model = this.model,
        netPrize = this.netPrize,
        isActive = this.isActive,
        isDeleted = this.isDeleted
    )
}