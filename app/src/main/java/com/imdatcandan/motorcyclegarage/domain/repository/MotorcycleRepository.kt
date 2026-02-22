package com.imdatcandan.motorcyclegarage.domain.repository

import com.imdatcandan.motorcyclegarage.domain.model.Motorcycle
import kotlinx.coroutines.flow.Flow

interface MotorcycleRepository {
    fun getAllMotorcycles(): Flow<List<Motorcycle>>
    suspend fun insertMotorcycle(motorcycle: Motorcycle)
    suspend fun deleteMotorcycle(motorcycle: Motorcycle)
    suspend fun getMotorcycleById(id: Int): Motorcycle?
    fun getOtherMotorcyclesByManufacturer(manufacturer: String, currentId: Int): Flow<List<Motorcycle>>
}
