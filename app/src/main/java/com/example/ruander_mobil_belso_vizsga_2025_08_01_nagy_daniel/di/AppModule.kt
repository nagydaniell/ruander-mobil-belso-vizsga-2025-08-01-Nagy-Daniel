package com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.di

import android.app.Application
import androidx.room.Room
import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.data.BicycleDao
import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.data.BicycleDatabase
import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.data.BicycleRepository
import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.data.IBicycleRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideBicycleDatabase(app: Application): BicycleDatabase{
        return Room.databaseBuilder(
            app,
            BicycleDatabase::class.java,
            "bicycle_db"
        ).fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    @Singleton
    fun provideBicycleDao(db: BicycleDatabase): BicycleDao{
        return db.bicycleDao()
    }

    @Provides
    @Singleton
    fun provideBicycleRepository(
        bicycleDao: BicycleDao
    ): IBicycleRepository{
        return BicycleRepository(bicycleDao)
    }

}