package com.example.callendar.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable
import java.util.Date

@Entity(tableName = "earning_calls")
@Serializable
data class EarningCall(
    @PrimaryKey val id: Int,
    val season: String,
    val stockSymbol: String,
    val time: Long, // Store as timestamp
    val link: String,
    val createdAt: Long,
    val updatedAt: Long
)

@Entity(tableName = "companies")
@Serializable
data class Company(
    @PrimaryKey val symbol: String,
    val name: String,
    val sectorId: Int,
    val tier: Int
)

@Entity(tableName = "sectors")
@Serializable
data class Sector(
    @PrimaryKey val id: Int,
    val name: String,
    val colorHex: String,
    val imageString: String
)

@Entity(tableName = "status_radio")
@Serializable
data class StatusRadio(
    @PrimaryKey val id: Int = 1,
    val databaseStatus: Int,
    val adminOnly: Int
)