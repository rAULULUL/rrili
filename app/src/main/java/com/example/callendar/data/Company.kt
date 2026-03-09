package com.example.callendar.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "companies")
data class Company(
    @PrimaryKey val symbol: String,
    val name: String,
    val sectorId: Int,
    val tier: Int
)