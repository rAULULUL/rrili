package com.example.callendar.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.callendar.viewmodel.AddTimeViewModel
import com.example.callendar.ui.components.DatePickerDialog
import com.example.callendar.ui.components.TimePickerDialog
import com.example.callendar.utils.timeZoneAbbr
import com.valentinilk.shimmer.shimmer
import java.util.Calendar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTimeScreen(
    stockSymbol: String,
    callSeason: String,
    databaseId: Int,
    onNavigateBack: () -> Unit,
    viewModel: AddTimeViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var showDeleteDialog by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewModel.loadData(databaseId, stockSymbol, callSeason)
    }

    // Date Picker
    if (uiState.showDatePicker) {
        DatePickerDialog(
            onDismiss = { viewModel.hideDatePicker() },
            onDateSelected = { millis ->
                viewModel.updateDate(millis)
            },
            initialDate = uiState.callDate.time
        )
    }

    // Time Picker
    if (uiState.showTimePicker) {
        val calendar = Calendar.getInstance().apply { time = uiState.callTime }
        TimePickerDialog(
            onDismiss = { viewModel.hideTimePicker() },
            onTimeSelected = { hour, minute ->
                viewModel.updateTime(hour, minute)
            },
            initialHour = calendar.get(Calendar.HOUR_OF_DAY),
            initialMinute = calendar.get(Calendar.MINUTE)
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (databaseId != 0) "Edit Time" else "Add Time") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    if (databaseId != 0) {
                        IconButton(onClick = { showDeleteDialog = true }) {
                            Icon(Icons.Default.Delete, contentDescription = "Delete")
                        }
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .then(if (uiState.isLoading) Modifier.shimmer() else Modifier),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Stock Symbol Display
            OutlinedTextField(
                value = stockSymbol,
                onValueChange = { },
                label = { Text("Stock Symbol") },
                readOnly = true,
                modifier = Modifier.fillMaxWidth()
            )

            // Date Picker
            OutlinedTextField(
                value = uiState.callDateString,
                onValueChange = { },
                label = { Text("Date") },
                readOnly = true,
                trailingIcon = {
                    IconButton(onClick = { viewModel.showDatePicker() }) {
                        Icon(Icons.Default.CalendarToday, contentDescription = "Select Date")
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )

            // Time Picker
            OutlinedTextField(
                value = uiState.callTimeString,
                onValueChange = { },
                label = { Text("Time") },
                readOnly = true,
                trailingIcon = {
                    IconButton(onClick = { viewModel.showTimePicker() }) {
                        Icon(Icons.Default.AccessTime, contentDescription = "Select Time")
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )

            // Timezone Dropdown
            var expanded by remember { mutableStateOf(false) }
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = it },
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = uiState.selectedTimeZone,
                    onValueChange = { },
                    label = { Text("Timezone") },
                    readOnly = true,
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor()
                )
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    timeZoneAbbr.forEach { timezone ->
                        DropdownMenuItem(
                            text = { Text(timezone) },
                            onClick = {
                                viewModel.updateTimezone(timezone)
                                expanded = false
                            }
                        )
                    }
                }
            }

            // Link Input
            OutlinedTextField(
                value = uiState.link,
                onValueChange = { viewModel.updateLink(it) },
                label = { Text("Meeting Link") },
                modifier = Modifier.fillMaxWidth(),
                isError = uiState.showEmptyLinkError
            )

            if (uiState.showEmptyLinkError) {
                Text(
                    text = "Link cannot be empty",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            // Save Button
            Button(
                onClick = {
                    viewModel.saveData(stockSymbol, callSeason) {
                        onNavigateBack()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = !uiState.isLoading
            ) {
                if (uiState.isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                } else {
                    Text("Save")
                }
            }
        }
    }

    // Delete Confirmation Dialog
    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Delete") },
            text = { Text("Are you sure you want to delete this record?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.deleteData {
                            onNavigateBack()
                        }
                        showDeleteDialog = false
                    }
                ) {
                    Text("Delete", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}