package com.imdatcandan.motorcyclegarage.domain.model

data class Motorcycle(
    val id: Int = 0,
    val manufacturer: String,
    val model: String,
    val power: Int,
    val type: MotorcycleType,
    val yearOfConstruction: Int
)
