package com.imdatcandan.motorcyclegarage.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.imdatcandan.motorcyclegarage.data.entity.MotorcycleEntity

@Database(entities = [MotorcycleEntity::class], version = 1, exportSchema = false)
abstract class MotorcycleDatabase : RoomDatabase() {
    abstract fun motorcycleDao(): MotorcycleDao
}
