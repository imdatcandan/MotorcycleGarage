package com.imdatcandan.motorcyclegarage.domain.usecase

import com.imdatcandan.motorcyclegarage.domain.model.MotorcycleDetail
import com.imdatcandan.motorcyclegarage.domain.repository.MotorcycleRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.Calendar
import javax.inject.Inject

class GetMotorcycleDetailUseCase @Inject constructor(
    private val repository: MotorcycleRepository
) {
    suspend operator fun invoke(id: Int): Flow<MotorcycleDetail?> {
        val motorcycle = repository.getMotorcycleById(id) ?: return kotlinx.coroutines.flow.flowOf(null)
        
        return repository.getOtherMotorcyclesByManufacturer(motorcycle.manufacturer, id).map { others ->
            val currentYear = Calendar.getInstance().get(Calendar.YEAR)
            MotorcycleDetail(
                motorcycle = motorcycle,
                age = currentYear - motorcycle.yearOfConstruction,
                sameManufacturerBikes = others
            )
        }
    }
}
