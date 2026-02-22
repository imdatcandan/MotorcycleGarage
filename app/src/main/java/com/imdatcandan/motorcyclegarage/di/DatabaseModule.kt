package com.imdatcandan.motorcyclegarage.di

import android.content.Context
import androidx.room.Room
import com.imdatcandan.motorcyclegarage.data.MotorcycleDao
import com.imdatcandan.motorcyclegarage.data.MotorcycleDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideMotorcycleDatabase(
        @ApplicationContext context: Context
    ): MotorcycleDatabase {
        return Room.databaseBuilder(
            context,
            MotorcycleDatabase::class.java,
            "motorcycle_database"
        ).build()
    }

    @Provides
    fun provideMotorcycleDao(database: MotorcycleDatabase): MotorcycleDao {
        return database.motorcycleDao()
    }
}
