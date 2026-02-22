package com.imdatcandan.motorcyclegarage.domain.usecase

import app.cash.turbine.test
import com.imdatcandan.motorcyclegarage.domain.model.Motorcycle
import com.imdatcandan.motorcyclegarage.domain.model.MotorcycleType
import com.imdatcandan.motorcyclegarage.domain.repository.MotorcycleRepository
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class GetMotorcyclesUseCaseTest {

    private val repository: MotorcycleRepository = mockk()
    private val getMotorcyclesUseCase = GetMotorcyclesUseCase(repository)

    @Test
    fun `invoke should return flow of motorcycles from repository`() = runTest {
        val motorcycles = listOf(
            Motorcycle(1, "Honda", "CBR", 100, MotorcycleType.SPORT, 2020),
            Motorcycle(2, "Yamaha", "R1", 200, MotorcycleType.CAFE_RACER, 2021)
        )
        every { repository.getAllMotorcycles() } returns flowOf(motorcycles)

        getMotorcyclesUseCase().test {
            assertEquals(motorcycles, awaitItem())
            awaitComplete()
        }
    }
}
