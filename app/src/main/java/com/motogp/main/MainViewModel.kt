package com.motogp.main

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
class MainViewModel @Inject constructor(
    private val driverRepository: DriverRepository
): ViewModel() {
    private val _uiState: MutableStateFlow<UiState<Boolean?>> = MutableStateFlow(UiState.Loading)
    val uiState: StateFlow<UiState<Boolean?>> get() = _uiState

    fun getFirstimeUser() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                driverRepository.getFirstimeuser()
                    .catch {
                        _uiState.value = UiState.Error(it.message.toString())
                    }
                    .collect {
                        _uiState.value = UiState.Success(it ?: true)
                    }
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message.toString())
            }
        }
    }

    fun saveFirsttimeUser(isFirstime: Boolean) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            driverRepository.saveFirstimeUser(isFirstime)
        }
    }

    fun insertDrivers(drivers: List<Driver>) {
        viewModelScope.launch {
            driverRepository.insertDrivers(drivers)
        }
    }

}