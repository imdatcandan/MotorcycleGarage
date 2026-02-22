package com.imdatcandan.motorcyclegarage.ui.model

import com.imdatcandan.motorcyclegarage.R
import com.imdatcandan.motorcyclegarage.domain.model.MotorcycleType

val MotorcycleType.displayNameRes: Int
    get() = when (this) {
        MotorcycleType.CRUISER -> R.string.type_cruiser
        MotorcycleType.ADVENTURE -> R.string.type_adventure
        MotorcycleType.SPORT -> R.string.type_sport
        MotorcycleType.CAFE_RACER -> R.string.type_cafe_racer
    }
