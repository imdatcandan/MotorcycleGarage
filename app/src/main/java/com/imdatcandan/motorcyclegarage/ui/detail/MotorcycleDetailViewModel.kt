package com.imdatcandan.motorcyclegarage.ui.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.imdatcandan.motorcyclegarage.domain.usecase.DeleteMotorcycleUseCase
import com.imdatcandan.motorcyclegarage.domain.usecase.GetMotorcycleDetailUseCase
import com.imdatcandan.motorcyclegarage.ui.mapper.toDomain
import com.imdatcandan.motorcyclegarage.ui.mapper.toUi
import com.imdatcandan.motorcyclegarage.ui.model.MotorcycleDetailUi
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class MotorcycleDetailViewModel @Inject constructor(
    private val getMotorcycleDetailUseCase: GetMotorcycleDetailUseCase,
    private val deleteMotorcycleUseCase: DeleteMotorcycleUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val motorcycleIdString: String = checkNotNull(savedStateHandle["motorcycleId"])
    private val motorcycleId: Int = motorcycleIdString.toInt()

    private val _eventFlow = MutableSharedFlow<UiEvent>()
    val eventFlow = _eventFlow.asSharedFlow()

    sealed class UiEvent {
        object DeleteSuccess : UiEvent()
    }

    val uiState: StateFlow<DetailUiState> = MutableStateFlow(motorcycleId)
        .flatMapLatest { id ->
            getMotorcycleDetailUseCase(id).map { detail ->
                if (detail == null) {
                    DetailUiState.Error
                } else {
                    DetailUiState.Success(
                        detail = MotorcycleDetailUi(
                            motorcycle = detail.motorcycle.toUi(),
                            age = detail.age,
                            sameManufacturerBikes = detail.sameManufacturerBikes.map { it.toUi() }
                        )
                    )
                }
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = DetailUiState.Loading
        )

    fun deleteMotorcycle() {
        viewModelScope.launch {
            val state = uiState.value
            if (state is DetailUiState.Success) {
                deleteMotorcycleUseCase(state.detail.motorcycle.toDomain())
                _eventFlow.emit(UiEvent.DeleteSuccess)
            }
        }
    }
}
