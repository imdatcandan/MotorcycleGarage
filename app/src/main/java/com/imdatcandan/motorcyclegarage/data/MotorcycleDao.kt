package com.imdatcandan.motorcyclegarage.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.imdatcandan.motorcyclegarage.data.entity.MotorcycleEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MotorcycleDao {
    @Query("SELECT * FROM motorcycles ORDER BY manufacturer ASC, model ASC")
    fun getAllMotorcycles(): Flow<List<MotorcycleEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMotorcycle(motorcycle: MotorcycleEntity)

    @Delete
    suspend fun deleteMotorcycle(motorcycle: MotorcycleEntity)

    @Query("SELECT * FROM motorcycles WHERE id = :id")
    suspend fun getMotorcycleById(id: Int): MotorcycleEntity?

    @Query("SELECT * FROM motorcycles WHERE manufacturer = :manufacturer AND id != :currentId")
    fun getOtherMotorcyclesByManufacturer(manufacturer: String, currentId: Int): Flow<List<MotorcycleEntity>>
}
