package com.imdatcandan.motorcyclegarage.domain.usecase

import com.imdatcandan.motorcyclegarage.domain.model.Motorcycle
import com.imdatcandan.motorcyclegarage.domain.repository.MotorcycleRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMotorcyclesUseCase @Inject constructor(
    private val repository: MotorcycleRepository
) {
    operator fun invoke(): Flow<List<Motorcycle>> {
        return repository.getAllMotorcycles()
    }
}
