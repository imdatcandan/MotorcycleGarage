package com.imdatcandan.motorcyclegarage.ui.model

data class MotorcycleDetailUi(
    val motorcycle: MotorcycleUi,
    val age: Int,
    val sameManufacturerBikes: List<MotorcycleUi>
)
