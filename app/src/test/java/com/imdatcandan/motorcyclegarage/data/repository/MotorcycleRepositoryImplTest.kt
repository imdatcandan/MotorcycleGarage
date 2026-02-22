package com.imdatcandan.motorcyclegarage.data.repository

import app.cash.turbine.test
import com.imdatcandan.motorcyclegarage.data.MotorcycleDao
import com.imdatcandan.motorcyclegarage.data.MotorcycleRepositoryImpl
import com.imdatcandan.motorcyclegarage.data.entity.MotorcycleEntity
import com.imdatcandan.motorcyclegarage.domain.model.Motorcycle
import com.imdatcandan.motorcyclegarage.domain.model.MotorcycleType
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class MotorcycleRepositoryImplTest {

    private lateinit var repository: MotorcycleRepositoryImpl
    private val dao: MotorcycleDao = mockk()

    @Before
    fun setUp() {
        repository = MotorcycleRepositoryImpl(dao)
    }

    @Test
    fun `getAllMotorcycles should return flow of motorcycles from dao`() = runTest {
        val entities = listOf(
            MotorcycleEntity(1, "Honda", "CBR", 100, MotorcycleType.SPORT, 2020),
            MotorcycleEntity(2, "Yamaha", "R1", 200, MotorcycleType.SPORT, 2021)
        )
        val expectedDomain = listOf(
            Motorcycle(1, "Honda", "CBR", 100, MotorcycleType.SPORT, 2020),
            Motorcycle(2, "Yamaha", "R1", 200, MotorcycleType.SPORT, 2021)
        )
        every { dao.getAllMotorcycles() } returns flowOf(entities)

        repository.getAllMotorcycles().test {
            assertEquals(expectedDomain, awaitItem())
            awaitComplete()
        }
    }

    @Test
    fun `getMotorcycleById should return motorcycle from dao`() = runTest {
        val entity = MotorcycleEntity(1, "Honda", "CBR", 100, MotorcycleType.SPORT, 2020)
        val expectedDomain = Motorcycle(1, "Honda", "CBR", 100, MotorcycleType.SPORT, 2020)
        coEvery { dao.getMotorcycleById(1) } returns entity

        val result = repository.getMotorcycleById(1)

        assertEquals(expectedDomain, result)
        coVerify { dao.getMotorcycleById(1) }
    }

    @Test
    fun `insertMotorcycle should call dao insert`() = runTest {
        val domain = Motorcycle(1, "Honda", "CBR", 100, MotorcycleType.SPORT, 2020)
        val entity = MotorcycleEntity(1, "Honda", "CBR", 100, MotorcycleType.SPORT, 2020)
        coEvery { dao.insertMotorcycle(entity) } returns Unit

        repository.insertMotorcycle(domain)

        coVerify { dao.insertMotorcycle(entity) }
    }

    @Test
    fun `deleteMotorcycle should call dao delete`() = runTest {
        val domain = Motorcycle(1, "Honda", "CBR", 100, MotorcycleType.SPORT, 2020)
        val entity = MotorcycleEntity(1, "Honda", "CBR", 100, MotorcycleType.SPORT, 2020)
        coEvery { dao.deleteMotorcycle(entity) } returns Unit

        repository.deleteMotorcycle(domain)

        coVerify { dao.deleteMotorcycle(entity) }
    }

    @Test
    fun `getOtherMotorcyclesByManufacturer should return flow of motorcycles from dao`() = runTest {
        val entities = listOf(
            MotorcycleEntity(2, "Honda", "CB500", 50, MotorcycleType.ADVENTURE, 2019)
        )
        val expectedDomain = listOf(
            Motorcycle(2, "Honda", "CB500", 50, MotorcycleType.ADVENTURE, 2019)
        )
        every { dao.getOtherMotorcyclesByManufacturer("Honda", 1) } returns flowOf(entities)

        repository.getOtherMotorcyclesByManufacturer("Honda", 1).test {
            assertEquals(expectedDomain, awaitItem())
            awaitComplete()
        }
    }
}
