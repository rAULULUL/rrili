package com.example.callendar.ui

import androidx.compose.animation.*
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.callendar.data.EarningCall
import com.example.callendar.data.Sector
import com.example.callendar.utils.formatDateTime
import java.util.Date

@Composable
fun SectorSection(
    sector: Sector,
    isExpanded: Boolean,
    onToggle: () -> Unit,
    adminMode: Boolean,
    earningCalls: List<EarningCall>,
    onCompanyClick: (Company) -> Unit
) {
    val releasedCount = sector.coverCompany.count { company ->
        earningCalls.any { it.stockSymbol == company.symbol && it.link.isNotEmpty() }
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column {
            // Header Button
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onToggle() }
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = when (sector.imageString) {
                            "digital" -> Icons.Default.PhoneAndroid
                            "social" -> Icons.Default.People
                            "ads" -> Icons.Default.Campaign
                            "game" -> Icons.Default.SportsEsports
                            "fintech" -> Icons.Default.AccountBalance
                            else -> Icons.Default.Business
                        },
                        contentDescription = null,
                        tint = Color(android.graphics.Color.parseColor(sector.colorHex))
                    )
                    Text(
                        text = sector.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Medium
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "$releasedCount/${sector.coverCompany.size}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Icon(
                        imageVector = if (isExpanded) 
                            Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                        contentDescription = if (isExpanded) "Collapse" else "Expand"
                    )
                }
            }

            // Expanded Content
            AnimatedVisibility(
                visible = isExpanded,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Column {
                    Divider()
                    sector.coverCompany.forEach { company ->
                        val call = earningCalls.find { 
                            it.stockSymbol == company.symbol 
                        }
                        CompanyItem(
                            company = company,
                            call = call,
                            adminMode = adminMode,
                            onClick = { onCompanyClick(company) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CompanyItem(
    company: Company,
    call: EarningCall?,
    adminMode: Boolean,
    onClick: () -> Unit
) {
    val hasLink = !call?.link.isNullOrEmpty()
    
    ListItem(
        modifier = Modifier.clickable { onClick() },
        headlineContent = {
            Text(
                text = company.symbol,
                fontWeight = FontWeight.Medium
            )
        },
        supportingContent = {
            call?.time?.let { time ->
                Text(
                    text = formatDateTime(Date(time)),
                    style = MaterialTheme.typography.bodySmall
                )
            }
        },
        trailingContent = {
            if (hasLink) {
                Icon(
                    imageVector = Icons.Default.Link,
                    contentDescription = "Has link",
                    tint = MaterialTheme.colorScheme.primary
                )
            } else {
                Icon(
                    imageVector = Icons.Default.LinkOff,
                    contentDescription = "No link",
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }
    )
}