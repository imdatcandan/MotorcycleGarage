package com.imdatcandan.motorcyclegarage.domain.usecase

import app.cash.turbine.test
import com.imdatcandan.motorcyclegarage.domain.model.Motorcycle
import com.imdatcandan.motorcyclegarage.domain.model.MotorcycleType
import com.imdatcandan.motorcyclegarage.domain.repository.MotorcycleRepository
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import java.util.Calendar

class GetMotorcycleDetailUseCaseTest {

    private val repository: MotorcycleRepository = mockk()
    private val getMotorcycleDetailUseCase = GetMotorcycleDetailUseCase(repository)

    @Test
    fun `invoke should return motorcycle detail when found`() = runTest {
        val motorcycle = Motorcycle(1, "Honda", "CBR", 100, MotorcycleType.SPORT, 2020)
        val otherBikes = listOf(Motorcycle(2, "Honda", "CB500", 50, MotorcycleType.ADVENTURE, 2019))
        val currentYear = Calendar.getInstance().get(Calendar.YEAR)
        val expectedAge = currentYear - 2020

        coEvery { repository.getMotorcycleById(1) } returns motorcycle
        every { repository.getOtherMotorcyclesByManufacturer("Honda", 1) } returns flowOf(otherBikes)

        getMotorcycleDetailUseCase(1).test {
            val result = awaitItem()
            assertEquals(motorcycle, result?.motorcycle)
            assertEquals(expectedAge, result?.age)
            assertEquals(otherBikes, result?.sameManufacturerBikes)
            awaitComplete()
        }
    }

    @Test
    fun `invoke should return null when motorcycle not found`() = runTest {
        coEvery { repository.getMotorcycleById(1) } returns null

        getMotorcycleDetailUseCase(1).test {
            assertNull(awaitItem())
            awaitComplete()
        }
    }
}
