package com.imdatcandan.motorcyclegarage.data

import com.imdatcandan.motorcyclegarage.data.mapper.toDomain
import com.imdatcandan.motorcyclegarage.data.mapper.toEntity
import com.imdatcandan.motorcyclegarage.domain.model.Motorcycle
import com.imdatcandan.motorcyclegarage.domain.repository.MotorcycleRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class MotorcycleRepositoryImpl @Inject constructor(
    private val motorcycleDao: MotorcycleDao
) : MotorcycleRepository {
    override fun getAllMotorcycles(): Flow<List<Motorcycle>> {
        return motorcycleDao.getAllMotorcycles().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun insertMotorcycle(motorcycle: Motorcycle) {
        motorcycleDao.insertMotorcycle(motorcycle.toEntity())
    }

    override suspend fun deleteMotorcycle(motorcycle: Motorcycle) {
        motorcycleDao.deleteMotorcycle(motorcycle.toEntity())
    }

    override suspend fun getMotorcycleById(id: Int): Motorcycle? {
        return motorcycleDao.getMotorcycleById(id)?.toDomain()
    }

    override fun getOtherMotorcyclesByManufacturer(manufacturer: String, currentId: Int): Flow<List<Motorcycle>> {
        return motorcycleDao.getOtherMotorcyclesByManufacturer(manufacturer, currentId).map { entities ->
            entities.map { it.toDomain() }
        }
    }
}
