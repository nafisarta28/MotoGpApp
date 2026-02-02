package com.motogp.ui.screen.detail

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
class DetailViewModel @Inject constructor(
    private val driverRepository: DriverRepository
): ViewModel() {
    private var _uiState: MutableStateFlow<UiState<Driver>> = MutableStateFlow(UiState.Loading)
    val uiState: StateFlow<UiState<Driver>> get() = _uiState


    fun getGameById(driverId: Int) {
        _uiState.value = UiState.Loading
        try {
            viewModelScope.launch {
                driverRepository.getFavoriteDriverById(driverId = driverId)
                    .catch {
                        _uiState.value = UiState.Error(it.message.toString())
                    }
                    .collect {
                        if(it == null) {
                            _uiState.value = UiState.Error("Found null data")
                        } else {
                            _uiState.value = UiState.Success(it)
                        }
                    }
            }
        } catch (e: Exception) {
            _uiState.value = UiState.Error(e.message.toString())
        }
    }

    fun insertFavoriteDriver(driver: Driver) {
        viewModelScope.launch {
            driverRepository.insertDriver(driver = driver)
        }
    }


}