package com.imdatcandan.motorcyclegarage.domain.model

data class MotorcycleDetail(
    val motorcycle: Motorcycle,
    val age: Int,
    val sameManufacturerBikes: List<Motorcycle>
)
