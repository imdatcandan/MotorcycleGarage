package com.imdatcandan.motorcyclegarage.di

import android.content.Context
import androidx.room.Room
import com.imdatcandan.motorcyclegarage.data.MotorcycleDao
import com.imdatcandan.motorcyclegarage.data.MotorcycleDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import dagger.hilt.testing.TestInstallIn
import javax.inject.Singleton

@Module
@TestInstallIn(
    components = [SingletonComponent::class],
    replaces = [DatabaseModule::class]
)
object TestDatabaseModule {

    @Provides
    @Singleton
    fun provideInMemoryDatabase(@ApplicationContext context: Context): MotorcycleDatabase {
        return Room.inMemoryDatabaseBuilder(
            context,
            MotorcycleDatabase::class.java
        ).allowMainThreadQueries().build()
    }

    @Provides
    fun provideMotorcycleDao(database: MotorcycleDatabase): MotorcycleDao {
        return database.motorcycleDao()
    }
}
