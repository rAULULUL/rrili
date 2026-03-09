package com.example.callendar.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.callendar.viewmodel.NovaContentViewModel
import com.example.callendar.data.sectors
import com.example.callendar.ui.components.ErrorView
import com.example.callendar.ui.components.LoadingView
import com.valentinilk.shimmer.shimmer

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NovaContentView(
    onNavigateToAddTime: (String, String, Int) -> Unit,
    onNavigateToWebView: (String) -> Unit,
    onNavigateToNoLink: () -> Unit,
    viewModel: NovaContentViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var adminMode by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = uiState.currentSeason,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Light
                    )
                },
                actions = {
                    IconButton(onClick = { adminMode = !adminMode }) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                imageVector = if (adminMode) 
                                    Icons.Default.VerifiedUser else Icons.Default.BarChart,
                                contentDescription = if (adminMode) "Editor" else "Viewer",
                                tint = if (adminMode) androidx.compose.ui.graphics.Color.Black else MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = if (adminMode) "Editor" else "Viewer",
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                    }
                }
            )
        }
    ) { padding ->
        when {
            uiState.isLoading && uiState.earningCalls.isEmpty() -> {
                LoadingView(modifier = Modifier.padding(padding))
            }
            uiState.error != null && uiState.earningCalls.isEmpty() -> {
                ErrorView(
                    message = uiState.error ?: "Unknown error",
                    onRetry = { viewModel.syncWithDatabase() },
                    modifier = Modifier.padding(padding)
                )
            }
            else -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .then(if (uiState.isLoading) Modifier.shimmer() else Modifier),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(sectors) { sector ->
                        SectorSection(
                            sector = sector,
                            isExpanded = uiState.expandedSectors[sector.id] ?: false,
                            onToggle = { viewModel.toggleSector(sector.id) },
                            adminMode = adminMode,
                            earningCalls = uiState.earningCalls,
                            onCompanyClick = { company ->
                                val call = viewModel.getCompanyCall(uiState.currentSeason, company.symbol)
                                if (adminMode) {
                                    onNavigateToAddTime(
                                        company.symbol,
                                        uiState.currentSeason,
                                        call?.id ?: 0
                                    )
                                } else {
                                    if (call?.link.isNullOrEmpty()) {
                                        onNavigateToNoLink()
                                    } else {
                                        onNavigateToWebView(call?.link ?: "")
                                    }
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}