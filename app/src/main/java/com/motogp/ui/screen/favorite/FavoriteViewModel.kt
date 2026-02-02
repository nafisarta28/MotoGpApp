package com.motogp.ui.screen.favorite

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
class FavoriteViewModel @Inject constructor(
    private val driverRepository: DriverRepository

): ViewModel() {
    private val _uiState: MutableStateFlow<UiState<List<Driver>>> = MutableStateFlow(UiState.Loading)
    val uiState: StateFlow<UiState<List<Driver>>> get() = _uiState

    fun getFavoriteDrivers() {

        viewModelScope.launch {
            _uiState.value = UiState.Loading

            try {
                driverRepository.getFavoriteDrivers()
                    .catch { _uiState.value = UiState.Error(it.message.toString()) }
                    .collect {
                        _uiState.value = UiState.Success(it)
                    }
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message.toString())
            }
        }
    }
}