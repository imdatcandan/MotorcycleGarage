package com.imdatcandan.motorcyclegarage.domain.usecase

import com.imdatcandan.motorcyclegarage.domain.model.Motorcycle
import com.imdatcandan.motorcyclegarage.domain.repository.MotorcycleRepository
import javax.inject.Inject

class DeleteMotorcycleUseCase @Inject constructor(
    private val repository: MotorcycleRepository
) {
    suspend operator fun invoke(motorcycle: Motorcycle) {
        repository.deleteMotorcycle(motorcycle)
    }
}
