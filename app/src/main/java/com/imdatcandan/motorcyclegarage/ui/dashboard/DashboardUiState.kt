package com.imdatcandan.motorcyclegarage.ui.dashboard

import com.imdatcandan.motorcyclegarage.ui.model.MotorcycleUi

sealed interface DashboardUiState {
    object Loading : DashboardUiState
    data class Success(
        val motorcycles: List<MotorcycleUi>,
    ) : DashboardUiState
    data class Error(val message: String) : DashboardUiState
}
