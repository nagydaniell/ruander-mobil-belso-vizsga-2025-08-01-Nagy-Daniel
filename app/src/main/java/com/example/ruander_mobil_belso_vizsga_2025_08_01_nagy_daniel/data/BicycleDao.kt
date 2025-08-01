package com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.model.Bicycle
import kotlinx.coroutines.flow.Flow

@Dao
interface BicycleDao {

    @Query("SELECT * FROM bicycles WHERE id = :id")
    suspend fun getByID(id: Int): Bicycle?

    @Query("SELECT * FROM bicycles ORDER BY id")
    fun getALL(): Flow<List<Bicycle>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(bicycle: Bicycle)

    @Update
    suspend fun update(bicycle: Bicycle)

    @Delete
    suspend fun delete(bicycle: Bicycle)

}