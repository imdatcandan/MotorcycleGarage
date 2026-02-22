package com.imdatcandan.motorcyclegarage.domain.usecase

import com.imdatcandan.motorcyclegarage.domain.model.Motorcycle
import com.imdatcandan.motorcyclegarage.domain.model.MotorcycleType
import com.imdatcandan.motorcyclegarage.domain.repository.MotorcycleRepository
import javax.inject.Inject

class SaveMotorcycleUseCase @Inject constructor(
    private val repository: MotorcycleRepository
) {
    suspend operator fun invoke(
        manufacturer: String,
        model: String,
        power: String,
        type: MotorcycleType,
        yearOfConstruction: String
    ): Result<Unit> {
        if (manufacturer.isBlank() || model.isBlank() || power.isBlank() || yearOfConstruction.isBlank()) {
            return Result.failure(Exception("Please fill in all fields"))
        }

        val powerInt = power.toIntOrNull() ?: return Result.failure(Exception("Power and Year must be valid numbers"))
        val yearInt = yearOfConstruction.toIntOrNull() ?: return Result.failure(Exception("Power and Year must be valid numbers"))

        val motorcycle = Motorcycle(
            manufacturer = manufacturer,
            model = model,
            power = powerInt,
            type = type,
            yearOfConstruction = yearInt
        )

        repository.insertMotorcycle(motorcycle)
        return Result.success(Unit)
    }
}
