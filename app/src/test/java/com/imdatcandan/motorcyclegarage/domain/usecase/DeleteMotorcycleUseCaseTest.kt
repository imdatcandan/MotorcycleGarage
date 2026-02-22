package com.imdatcandan.motorcyclegarage.domain.usecase

import com.imdatcandan.motorcyclegarage.domain.model.Motorcycle
import com.imdatcandan.motorcyclegarage.domain.model.MotorcycleType
import com.imdatcandan.motorcyclegarage.domain.repository.MotorcycleRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Test

class DeleteMotorcycleUseCaseTest {

    private val repository: MotorcycleRepository = mockk()
    private val deleteMotorcycleUseCase = DeleteMotorcycleUseCase(repository)

    @Test
    fun `invoke should call repository deleteMotorcycle`() = runTest {
        val motorcycle = Motorcycle(
            id = 1,
            manufacturer = "Honda",
            model = "CBR",
            power = 100,
            type = MotorcycleType.SPORT,
            yearOfConstruction = 2020
        )
        coEvery { repository.deleteMotorcycle(motorcycle) } returns Unit

        deleteMotorcycleUseCase(motorcycle)

        coVerify { repository.deleteMotorcycle(motorcycle) }
    }
}
