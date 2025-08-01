package com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.data.IBicycleRepository
import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.dto.BicycleDto
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BicycleViewModel @Inject constructor(
    private val repository: IBicycleRepository
): ViewModel() {

    private val _state = MutableStateFlow(BicycleUiState())
    val state: StateFlow<BicycleUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            repository.populateDefaultsIfNeeded()
        }
        loadBicycles()
    }

    private fun loadBicycles() {
        viewModelScope.launch {
            repository.getAllBicycles()
                .onStart { _state.update { it.copy(isLoading = true) } }
                .catch { e ->
                    _state.update { it.copy(isLoading = false, error = e.message) }
                }
                .collect { bicycleList ->
                    _state.update {
                        it.copy(bicycles = bicycleList, isLoading = false, error = null)
                    }
                }
        }
    }

    fun deleteBicycle(bicycleDto: BicycleDto){
        viewModelScope.launch {
            try {
                repository.deleteBicycle(bicycleDto)
                loadBicycles()
            } catch (e: Exception){
                _state.update { it.copy(error = e.message) }
            }
        }
    }

    fun insertBicycle(bicycleDto: BicycleDto){
        viewModelScope.launch {
            try {
                repository.insertBicycle(bicycleDto)
                loadBicycles()
            } catch (e: Exception){
                _state.update { it.copy(error = e.message) }
            }
        }
    }

    fun updateBicycle(bicycleDto: BicycleDto){
        viewModelScope.launch {
            try {
                repository.updateBicycle(bicycleDto)
                loadBicycles()
            } catch (e: Exception){
                _state.update { it.copy(error = e.message) }
            }
        }
    }

    fun clearError(){
        _state.update { it.copy(error = null) }
    }

}