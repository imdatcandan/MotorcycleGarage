package com.imdatcandan.motorcyclegarage.ui.add

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.imdatcandan.motorcyclegarage.domain.model.MotorcycleType
import com.imdatcandan.motorcyclegarage.domain.usecase.SaveMotorcycleUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import java.util.Calendar
import javax.inject.Inject

@HiltViewModel
class AddMotorcycleViewModel @Inject constructor(
    private val saveMotorcycleUseCase: SaveMotorcycleUseCase
) : ViewModel() {

    private val currentYear = Calendar.getInstance().get(Calendar.YEAR)

    var manufacturer by mutableStateOf("")
    var model by mutableStateOf("")
    var power by mutableStateOf("")
    var type by mutableStateOf(MotorcycleType.CRUISER)
    var yearOfConstruction by mutableStateOf(currentYear.toString())

    private val _eventFlow = MutableSharedFlow<UiEvent>()
    val eventFlow = _eventFlow.asSharedFlow()

    sealed class UiEvent {
        object SaveSuccess : UiEvent()
        data class ShowSnackbar(val message: String) : UiEvent()
    }

    fun saveMotorcycle() {
        viewModelScope.launch {
            val result = saveMotorcycleUseCase(
                manufacturer = manufacturer,
                model = model,
                power = power,
                type = type,
                yearOfConstruction = yearOfConstruction
            )
            
            result.onSuccess {
                _eventFlow.emit(UiEvent.SaveSuccess)
            }
            result.onFailure { e ->
                _eventFlow.emit(UiEvent.ShowSnackbar(e.message ?: "Unknown error"))
            }
        }
    }
}
