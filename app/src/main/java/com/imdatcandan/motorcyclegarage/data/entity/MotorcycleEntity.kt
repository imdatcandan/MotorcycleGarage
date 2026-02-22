package com.imdatcandan.motorcyclegarage.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.imdatcandan.motorcyclegarage.domain.model.MotorcycleType

@Entity(tableName = "motorcycles")
data class MotorcycleEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val manufacturer: String,
    val model: String,
    val power: Int,
    val type: MotorcycleType,
    val yearOfConstruction: Int
)
