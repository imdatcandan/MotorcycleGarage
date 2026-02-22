package com.imdatcandan.motorcyclegarage.ui.mapper

import com.imdatcandan.motorcyclegarage.domain.model.Motorcycle
import com.imdatcandan.motorcyclegarage.ui.model.MotorcycleUi

fun Motorcycle.toUi(): MotorcycleUi {
    return MotorcycleUi(
        id = id,
        manufacturer = manufacturer,
        model = model,
        power = power,
        type = type,
        yearOfConstruction = yearOfConstruction
    )
}

fun MotorcycleUi.toDomain(): Motorcycle {
    return Motorcycle(
        id = id,
        manufacturer = manufacturer,
        model = model,
        power = power,
        type = type,
        yearOfConstruction = yearOfConstruction
    )
}
