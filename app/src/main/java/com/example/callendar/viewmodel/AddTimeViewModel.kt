package com.example.callendar.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.callendar.data.*
import com.example.callendar.utils.hourAndMinutesToString
import com.example.callendar.utils.monthAndDateToString
import com.example.callendar.utils.outputTimezoneOffsetString
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.Date
import javax.inject.Inject

data class AddTimeUiState(
    val callTime: Date = Date(),
    val callDate: Date = Date(),
    val callTimeString: String = "",
    val callDateString: String = "",
    val selectedTimeZone: String = "EDT",
    val selectedTimeZoneOffset: String = "",
    val link: String = "",
    val isLoading: Boolean = false,
    val showEmptyLinkError: Boolean = false,
    val uploadFinished: Boolean = false,
    val existingData: EarningCall? = null,
    val existingMaxId: Int = 0,
    val showDatePicker: Boolean = false,
    val showTimePicker: Boolean = false
)

@HiltViewModel
class AddTimeViewModel @Inject constructor(
    private val repository: EarningCallRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(AddTimeUiState())
    val uiState: StateFlow<AddTimeUiState> = _uiState.asStateFlow()

    fun loadData(databaseId: Int, stockSymbol: String, callSeason: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            
            if (databaseId != 0) {
                val existing = repository.getCallById(databaseId)
                existing?.let { call ->
                    _uiState.update {
                        it.copy(
                            existingData = call,
                            link = call.link,
                            callTime = Date(call.time),
                            callDate = Date(call.time),
                            callTimeString = hourAndMinutesToString(Date(call.time)),
                            callDateString = monthAndDateToString(Date(call.time)),
                            isLoading = false
                        )
                    }
                }
            } else {
                val calls = repository.getCallsBySeason(callSeason).first()
                val maxId = calls.maxOfOrNull { it.id } ?: 0
                _uiState.update {
                    it.copy(
                        existingMaxId = maxId + 1,
                        isLoading = false
                    )
                }
            }
            refreshData()
        }
    }

    fun updateTimezone(timezone: String) {
        _uiState.update {
            it.copy(
                selectedTimeZone = timezone,
                selectedTimeZoneOffset = outputTimezoneOffsetString(timezone)
            )
        }
        refreshData()
    }

    fun updateLink(link: String) {
        _uiState.update { 
            it.copy(
                link = link,
                showEmptyLinkError = false
            )
        }
    }
    
    fun updateDate(dateMillis: Long) {
        _uiState.update {
            it.copy(
                callDate = Date(dateMillis),
                callDateString = monthAndDateToString(Date(dateMillis))
            )
        }
    }
    
    fun updateTime(hour: Int, minute: Int) {
        val calendar = Calendar.getInstance().apply {
            time = _uiState.value.callTime
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, minute)
        }
        _uiState.update {
            it.copy(
                callTime = calendar.time,
                callTimeString = String.format("%02d:%02d", hour, minute)
            )
        }
    }
    
    fun showDatePicker() {
        _uiState.update { it.copy(showDatePicker = true) }
    }
    
    fun hideDatePicker() {
        _uiState.update { it.copy(showDatePicker = false) }
    }
    
    fun showTimePicker() {
        _uiState.update { it.copy(showTimePicker = true) }
    }
    
    fun hideTimePicker() {
        _uiState.update { it.copy(showTimePicker = false) }
    }

    private fun refreshData() {
        _uiState.update { current ->
            current.copy(
                callTimeString = hourAndMinutesToString(current.callTime),
                callDateString = monthAndDateToString(current.callDate),
                selectedTimeZoneOffset = outputTimezoneOffsetString(current.selectedTimeZone)
            )
        }
    }

    fun saveData(stockSymbol: String, callSeason: String, onSuccess: () -> Unit) {
        val currentState = _uiState.value
        
        if (currentState.link.isEmpty()) {
            _uiState.update { it.copy(showEmptyLinkError = true) }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            
            try {
                // Combine date and time
                val calendar = Calendar.getInstance().apply {
                    time = currentState.callDate
                    val timeCal = Calendar.getInstance().apply { time = currentState.callTime }
                    set(Calendar.HOUR_OF_DAY, timeCal.get(Calendar.HOUR_OF_DAY))
                    set(Calendar.MINUTE, timeCal.get(Calendar.MINUTE))
                    set(Calendar.SECOND, 0)
                }
                
                val newCall = EarningCall(
                    id = currentState.existingData?.id ?: currentState.existingMaxId,
                    season = callSeason,
                    stockSymbol = stockSymbol,
                    time = calendar.timeInMillis,
                    link = currentState.link,
                    createdAt = currentState.existingData?.createdAt ?: System.currentTimeMillis(),
                    updatedAt = System.currentTimeMillis()
                )
                
                repository.insertCall(newCall)
                _uiState.update { it.copy(isLoading = false, uploadFinished = true) }
                onSuccess()
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }

    fun deleteData(onSuccess: () -> Unit) {
        val id = _uiState.value.existingData?.id ?: return
        
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            
            try {
                repository.deleteCall(id)
                _uiState.update { it.copy(isLoading = false) }
                onSuccess()
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }
}