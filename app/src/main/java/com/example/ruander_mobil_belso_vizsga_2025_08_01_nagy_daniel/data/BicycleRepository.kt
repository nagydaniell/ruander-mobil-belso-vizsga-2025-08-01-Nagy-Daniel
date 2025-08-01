package com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.data

import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.dto.BicycleDto
import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.mapper.toDto
import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.mapper.toEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.text.insert

@Singleton
class BicycleRepository @Inject constructor(
    private val bicycleDao: BicycleDao
) : IBicycleRepository {

    override fun getAllBicycles(): Flow<List<BicycleDto>> = flow {
        val bicycles = bicycleDao.getALL().first()

        val dtoList = bicycles.map { bicycle ->
            bicycle.toDto()
        }
        emit(dtoList)
    }

    override suspend fun insertBicycle(bicycleDto: BicycleDto) {
        bicycleDao.insert(bicycleDto.toEntity())
    }

    override suspend fun updateBicycle(bicycleDto: BicycleDto) {
        bicycleDao.update(bicycleDto.toEntity())
    }

    override suspend fun deleteBicycle(bicycleDto: BicycleDto) {
        bicycleDao.delete(bicycleDto.toEntity())
    }

    override suspend fun getBicycleById(id: Int): BicycleDto? {
        val bicycle = bicycleDao.getByID(id) ?: return null

        return bicycle.toDto()
    }

    override suspend fun populateDefaultsIfNeeded() {
        val bicycles = bicycleDao.getALL().first()

        if (bicycles.isEmpty()){
            val sampleDtos = listOf(
                BicycleDto(0, "Specialized", "Roubaix SL8 Sport", "1200000", true, false),
                BicycleDto(0, "Giant", "TCR Advanced 1 Disc", "1150000", false, false),
                BicycleDto(0, "Merida", "Scultura 6000", "1100000", true, true)
            )

            val sampleBicycles = sampleDtos.map { dto ->
                dto.toEntity()
            }
            sampleBicycles.forEach { bicycleDao.insert(it) }
        }
    }

}