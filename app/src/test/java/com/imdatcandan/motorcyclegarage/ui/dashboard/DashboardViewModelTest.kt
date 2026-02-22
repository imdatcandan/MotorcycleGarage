package com.imdatcandan.motorcyclegarage.ui.dashboard

import app.cash.turbine.test
import com.imdatcandan.motorcyclegarage.MainDispatcherRule
import com.imdatcandan.motorcyclegarage.domain.model.Motorcycle
import com.imdatcandan.motorcyclegarage.domain.model.MotorcycleType
import com.imdatcandan.motorcyclegarage.domain.usecase.DeleteMotorcycleUseCase
import com.imdatcandan.motorcyclegarage.domain.usecase.GetMotorcyclesUseCase
import com.imdatcandan.motorcyclegarage.ui.mapper.toUi
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class DashboardViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var viewModel: DashboardViewModel
    private val getMotorcyclesUseCase: GetMotorcyclesUseCase = mockk()
    private val deleteMotorcycleUseCase: DeleteMotorcycleUseCase = mockk()

    @Before
    fun setUp() {
        every { getMotorcyclesUseCase() } returns flowOf(emptyList())
    }

    @Test
    fun `uiState should reflect Success state when use case returns motorcycles`() = runTest {
        val motorcycles = listOf(
            Motorcycle(1, "Honda", "CBR", 100, MotorcycleType.SPORT, 2020)
        )
        every { getMotorcyclesUseCase() } returns flowOf(motorcycles)

        viewModel = DashboardViewModel(getMotorcyclesUseCase, deleteMotorcycleUseCase)

        viewModel.uiState.test {
            var state = awaitItem()
            if (state is DashboardUiState.Loading) {
                state = awaitItem()
            }
            
            assertTrue(state is DashboardUiState.Success)
            val successState = state as DashboardUiState.Success
            assertEquals(motorcycles.size, successState.motorcycles.size)
            assertEquals(motorcycles[0].model, successState.motorcycles[0].model)
        }
    }

    @Test
    fun `deleteMotorcycle should call delete use case`() = runTest {
        val motorcycle = Motorcycle(1, "Honda", "CBR", 100, MotorcycleType.SPORT, 2020)
        every { getMotorcyclesUseCase() } returns flowOf(listOf(motorcycle))
        coEvery { deleteMotorcycleUseCase(any()) } returns Unit

        viewModel = DashboardViewModel(getMotorcyclesUseCase, deleteMotorcycleUseCase)
        
        viewModel.uiState.test {
            var state = awaitItem()
            if (state is DashboardUiState.Loading) {
                state = awaitItem()
            }
            assertTrue(state is DashboardUiState.Success)
            
            val motorcycleUi = (state as DashboardUiState.Success).motorcycles[0]
            viewModel.deleteMotorcycle(motorcycleUi)
            
            coVerify { deleteMotorcycleUseCase(match { it.id == motorcycleUi.id }) }
        }
    }
}
