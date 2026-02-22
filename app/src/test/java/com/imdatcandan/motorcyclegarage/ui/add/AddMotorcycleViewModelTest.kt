package com.imdatcandan.motorcyclegarage.ui.add

import app.cash.turbine.test
import com.imdatcandan.motorcyclegarage.MainDispatcherRule
import com.imdatcandan.motorcyclegarage.domain.model.MotorcycleType
import com.imdatcandan.motorcyclegarage.domain.usecase.SaveMotorcycleUseCase
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class AddMotorcycleViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var viewModel: AddMotorcycleViewModel
    private val saveMotorcycleUseCase: SaveMotorcycleUseCase = mockk()

    @Before
    fun setUp() {
        viewModel = AddMotorcycleViewModel(saveMotorcycleUseCase)
    }

    @Test
    fun `saveMotorcycle should emit SaveSuccess when use case returns success`() = runTest {
        viewModel.manufacturer = "Honda"
        viewModel.model = "CBR"
        viewModel.power = "100"
        viewModel.type = MotorcycleType.SPORT
        viewModel.yearOfConstruction = "2020"

        coEvery { 
            saveMotorcycleUseCase(any(), any(), any(), any(), any()) 
        } returns Result.success(Unit)

        viewModel.eventFlow.test {
            viewModel.saveMotorcycle()
            assertEquals(AddMotorcycleViewModel.UiEvent.SaveSuccess, awaitItem())
        }
    }

    @Test
    fun `saveMotorcycle should emit ShowSnackbar when use case returns failure`() = runTest {
        val errorMessage = "Validation Error"
        coEvery { 
            saveMotorcycleUseCase(any(), any(), any(), any(), any()) 
        } returns Result.failure(Exception(errorMessage))

        viewModel.eventFlow.test {
            viewModel.saveMotorcycle()
            val event = awaitItem() as AddMotorcycleViewModel.UiEvent.ShowSnackbar
            assertEquals(errorMessage, event.message)
        }
    }
}
