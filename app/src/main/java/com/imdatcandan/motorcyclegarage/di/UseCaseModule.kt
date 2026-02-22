package com.imdatcandan.motorcyclegarage.di

import com.imdatcandan.motorcyclegarage.domain.repository.MotorcycleRepository
import com.imdatcandan.motorcyclegarage.domain.usecase.DeleteMotorcycleUseCase
import com.imdatcandan.motorcyclegarage.domain.usecase.GetMotorcycleDetailUseCase
import com.imdatcandan.motorcyclegarage.domain.usecase.GetMotorcyclesUseCase
import com.imdatcandan.motorcyclegarage.domain.usecase.SaveMotorcycleUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    @Singleton
    fun provideGetMotorcyclesUseCase(repository: MotorcycleRepository): GetMotorcyclesUseCase {
        return GetMotorcyclesUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideGetMotorcycleDetailUseCase(repository: MotorcycleRepository): GetMotorcycleDetailUseCase {
        return GetMotorcycleDetailUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideSaveMotorcycleUseCase(repository: MotorcycleRepository): SaveMotorcycleUseCase {
        return SaveMotorcycleUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideDeleteMotorcycleUseCase(repository: MotorcycleRepository): DeleteMotorcycleUseCase {
        return DeleteMotorcycleUseCase(repository)
    }
}
