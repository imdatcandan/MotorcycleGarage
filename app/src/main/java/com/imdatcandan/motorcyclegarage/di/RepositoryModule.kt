package com.imdatcandan.motorcyclegarage.di

import com.imdatcandan.motorcyclegarage.data.MotorcycleRepositoryImpl
import com.imdatcandan.motorcyclegarage.domain.repository.MotorcycleRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindMotorcycleRepository(
        motorcycleRepositoryImpl: MotorcycleRepositoryImpl
    ): MotorcycleRepository
}
