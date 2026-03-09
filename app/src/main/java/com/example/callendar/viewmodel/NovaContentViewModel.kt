package com.example.callendar.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.callendar.data.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class NovaContentUiState(
    val currentSeason: String = "2Q24",
    val earningCalls: List<EarningCall> = emptyList(),
    val expandedSectors: Map<Int, Boolean> = emptyMap(),
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class NovaContentViewModel @Inject constructor(
    private val repository: EarningCallRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(NovaContentUiState())
    val uiState: StateFlow<NovaContentUiState> = _uiState.asStateFlow()

    init {
        syncWithDatabase()
    }

    fun toggleSector(sectorId: Int) {
        _uiState.update { current ->
            val currentExpanded = current.expandedSectors[sectorId] ?: false
            current.copy(
                expandedSectors = current.expandedSectors + (sectorId to !currentExpanded)
            )
        }
    }

    fun syncWithDatabase() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            try {
                repository.getCallsBySeason(_uiState.value.currentSeason)
                    .collect { calls ->
                        _uiState.update { 
                            it.copy(
                                earningCalls = calls,
                                isLoading = false
                            )
                        }
                    }
            } catch (e: Exception) {
                _uiState.update { 
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Unknown error"
                    )
                }
            }
        }
    }

    fun getCompanyCall(season: String, symbol: String): EarningCall? {
        return _uiState.value.earningCalls.find { 
            it.season == season && it.stockSymbol == symbol 
        }
    }
}