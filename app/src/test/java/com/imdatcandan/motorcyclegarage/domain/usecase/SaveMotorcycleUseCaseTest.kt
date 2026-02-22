package com.imdatcandan.motorcyclegarage.domain.usecase

import com.imdatcandan.motorcyclegarage.domain.model.MotorcycleType
import com.imdatcandan.motorcyclegarage.domain.repository.MotorcycleRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SaveMotorcycleUseCaseTest {

    private val repository: MotorcycleRepository = mockk()
    private val saveMotorcycleUseCase = SaveMotorcycleUseCase(repository)

    @Test
    fun `invoke should return failure when fields are blank`() = runTest {
        val result = saveMotorcycleUseCase("", "CBR", "100",    MotorcycleType.SPORT, "2020")
        assertTrue(result.isFailure)
        assertEquals("Please fill in all fields", result.exceptionOrNull()?.message)
        coVerify(exactly = 0) { repository.insertMotorcycle(any()) }
    }

    @Test
    fun `invoke should return failure when power is invalid`() = runTest {
        val result = saveMotorcycleUseCase("Honda", "CBR", "abc", MotorcycleType.SPORT, "2020")
        assertTrue(result.isFailure)
        assertEquals("Power and Year must be valid numbers", result.exceptionOrNull()?.message)
        coVerify(exactly = 0) { repository.insertMotorcycle(any()) }
    }

    @Test
    fun `invoke should return failure when year is invalid`() = runTest {
        val result = saveMotorcycleUseCase("Honda", "CBR", "100", MotorcycleType.SPORT, "def")
        assertTrue(result.isFailure)
        assertEquals("Power and Year must be valid numbers", result.exceptionOrNull()?.message)
        coVerify(exactly = 0) { repository.insertMotorcycle(any()) }
    }

    @Test
    fun `invoke should call repository insert and return success when inputs are valid`() = runTest {
        coEvery { repository.insertMotorcycle(any()) } returns Unit

        val result = saveMotorcycleUseCase("Honda", "CBR", "100", MotorcycleType.SPORT, "2020")

        assertTrue(result.isSuccess)
        coVerify { 
            repository.insertMotorcycle(match { 
                it.manufacturer == "Honda" && 
                it.model == "CBR" && 
                it.power == 100 && 
                it.type == MotorcycleType.SPORT &&
                it.yearOfConstruction == 2020 
            }) 
        }
    }
}
