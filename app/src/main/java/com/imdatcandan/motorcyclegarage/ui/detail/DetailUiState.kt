package com.imdatcandan.motorcyclegarage.ui.detail

import com.imdatcandan.motorcyclegarage.ui.model.MotorcycleDetailUi

sealed interface DetailUiState {
    object Loading : DetailUiState
    data class Success(val detail: MotorcycleDetailUi) : DetailUiState
    object Error : DetailUiState
}
