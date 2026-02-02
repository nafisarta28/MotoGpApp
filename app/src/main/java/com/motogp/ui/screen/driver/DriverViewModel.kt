package com.motogp.ui.screen.driver

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.motogp.data.DriverRepository
import com.motogp.data.domain.Driver
import com.motogp.handler.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DriverViewModel @Inject constructor(
    private val driverRepository: DriverRepository
): ViewModel() {
    private val _uiState: MutableStateFlow<UiState<List<Driver>>> = MutableStateFlow(UiState.Loading)
    val uiState: StateFlow<UiState<List<Driver>>> get() = _uiState

    private val _query = mutableStateOf("")
    val query: State<String> get() = _query

    fun onUpdateQuery(query: String) {
        _query.value = query
    }

    fun getDrivers() {
        viewModelScope.launch {
            try {
                driverRepository.getDrivers()
                    .catch {
                        _uiState.value = UiState.Error(it.message.toString())
                    }
                    .collect {
                        _uiState.value = UiState.Success(it)
                    }
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message.toString())
            }
        }
    }

    fun getSearchDrivers() {
        if (query.value.isEmpty()) {
            getDrivers()
        } else {
            viewModelScope.launch {
                try {
                    driverRepository.getSearch(query.value)
                        .catch {
                            _uiState.value = UiState.Error(it.message.toString())
                        }
                        .collect {
                            _uiState.value = UiState.Success(it)
                        }
                } catch (e: Exception) {
                    _uiState.value = UiState.Error(e.message.toString())
                }
            }
        }


    }

}