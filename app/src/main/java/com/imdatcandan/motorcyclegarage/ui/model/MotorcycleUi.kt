package com.imdatcandan.motorcyclegarage.ui.model

import com.imdatcandan.motorcyclegarage.domain.model.MotorcycleType

data class MotorcycleUi(
    val id: Int,
    val manufacturer: String,
    val model: String,
    val power: Int,
    val type: MotorcycleType,
    val yearOfConstruction: Int,
    val displayPower: String = "$power HP"
)
