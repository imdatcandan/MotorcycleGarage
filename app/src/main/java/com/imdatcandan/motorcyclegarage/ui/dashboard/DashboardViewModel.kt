package com.imdatcandan.motorcyclegarage.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.imdatcandan.motorcyclegarage.domain.usecase.DeleteMotorcycleUseCase
import com.imdatcandan.motorcyclegarage.domain.usecase.GetMotorcyclesUseCase
import com.imdatcandan.motorcyclegarage.ui.mapper.toDomain
import com.imdatcandan.motorcyclegarage.ui.mapper.toUi
import com.imdatcandan.motorcyclegarage.ui.model.MotorcycleUi
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val getMotorcyclesUseCase: GetMotorcyclesUseCase,
    private val deleteMotorcycleUseCase: DeleteMotorcycleUseCase
) : ViewModel() {

    val uiState: StateFlow<DashboardUiState> = getMotorcyclesUseCase()
        .map { list -> DashboardUiState.Success(list.map { it.toUi() }) }
        .catch { e -> DashboardUiState.Error(e.message ?: "Unknown error") }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = DashboardUiState.Loading
        )

    fun deleteMotorcycle(motorcycleUi: MotorcycleUi) {
        viewModelScope.launch {
            try {
                deleteMotorcycleUseCase(motorcycleUi.toDomain())
            } catch (e: Exception) {
                // Error handling
            }
        }
    }
}
