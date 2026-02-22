package com.imdatcandan.motorcyclegarage.data.mapper

import com.imdatcandan.motorcyclegarage.data.entity.MotorcycleEntity
import com.imdatcandan.motorcyclegarage.domain.model.Motorcycle

fun MotorcycleEntity.toDomain(): Motorcycle {
    return Motorcycle(
        id = id,
        manufacturer = manufacturer,
        model = model,
        power = power,
        type = type,
        yearOfConstruction = yearOfConstruction
    )
}

fun Motorcycle.toEntity(): MotorcycleEntity {
    return MotorcycleEntity(
        id = id,
        manufacturer = manufacturer,
        model = model,
        power = power,
        type = type,
        yearOfConstruction = yearOfConstruction
    )
}
