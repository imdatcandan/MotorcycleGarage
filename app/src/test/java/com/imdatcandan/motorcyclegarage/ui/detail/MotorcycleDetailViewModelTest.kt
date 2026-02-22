package com.imdatcandan.motorcyclegarage.ui.detail

import androidx.lifecycle.SavedStateHandle
import app.cash.turbine.test
import com.imdatcandan.motorcyclegarage.MainDispatcherRule
import com.imdatcandan.motorcyclegarage.domain.model.Motorcycle
import com.imdatcandan.motorcyclegarage.domain.model.MotorcycleDetail
import com.imdatcandan.motorcyclegarage.domain.model.MotorcycleType
import com.imdatcandan.motorcyclegarage.domain.usecase.DeleteMotorcycleUseCase
import com.imdatcandan.motorcyclegarage.domain.usecase.GetMotorcycleDetailUseCase
import com.imdatcandan.motorcyclegarage.ui.mapper.toUi
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class MotorcycleDetailViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var viewModel: MotorcycleDetailViewModel
    private val getMotorcycleDetailUseCase: GetMotorcycleDetailUseCase = mockk()
    private val deleteMotorcycleUseCase: DeleteMotorcycleUseCase = mockk()
    private val savedStateHandle: SavedStateHandle = SavedStateHandle(mapOf("motorcycleId" to "1"))

    @Before
    fun setUp() {
        coEvery { getMotorcycleDetailUseCase(any()) } returns flowOf(null)
    }

    @Test
    fun `uiState should reflect Success when use case returns motorcycle detail`() = runTest {
        val motorcycle = Motorcycle(1, "Honda", "CBR", 100, MotorcycleType.SPORT, 2020)
        val others = listOf(Motorcycle(2, "Honda", "CB500", 50, MotorcycleType.ADVENTURE, 2019))
        val detail = MotorcycleDetail(motorcycle, 4, others)

        coEvery { getMotorcycleDetailUseCase(1) } returns flowOf(detail)

        viewModel = MotorcycleDetailViewModel(getMotorcycleDetailUseCase, deleteMotorcycleUseCase, savedStateHandle)

        viewModel.uiState.test {
            var state = awaitItem()
            if (state is DetailUiState.Loading) {
                state = awaitItem()
            }
            assertTrue(state is DetailUiState.Success)
            val successState = state as DetailUiState.Success
            assertEquals(motorcycle.toUi(), successState.detail.motorcycle)
            assertEquals(4, successState.detail.age)
            assertEquals(others.map { it.toUi() }, successState.detail.sameManufacturerBikes)
        }
    }

    @Test
    fun `uiState should reflect Error when motorcycle is not found`() = runTest {
        coEvery { getMotorcycleDetailUseCase(1) } returns flowOf(null)

        viewModel = MotorcycleDetailViewModel(getMotorcycleDetailUseCase, deleteMotorcycleUseCase, savedStateHandle)

        viewModel.uiState.test {
            var state = awaitItem()
            if (state is DetailUiState.Loading) {
                state = awaitItem()
            }
            assertTrue(state is DetailUiState.Error)
        }
    }

    @Test
    fun `deleteMotorcycle should call delete use case and emit DeleteSuccess`() = runTest {
        val motorcycle = Motorcycle(1, "Honda", "CBR", 100, MotorcycleType.SPORT, 2020)
        val detail = MotorcycleDetail(motorcycle, 4, emptyList())
        
        coEvery { getMotorcycleDetailUseCase(1) } returns flowOf(detail)
        coEvery { deleteMotorcycleUseCase(any()) } returns Unit

        viewModel = MotorcycleDetailViewModel(getMotorcycleDetailUseCase, deleteMotorcycleUseCase, savedStateHandle)
        
        viewModel.uiState.test {
            var state = awaitItem()
            if (state is DetailUiState.Loading) {
                state = awaitItem()
            }
            assertTrue(state is DetailUiState.Success)
            
            viewModel.eventFlow.test {
                viewModel.deleteMotorcycle()
                assertEquals(MotorcycleDetailViewModel.UiEvent.DeleteSuccess, awaitItem())
            }
        }

        coVerify { deleteMotorcycleUseCase(match { it.id == 1 }) }
    }
}
