package com.example.callendar.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface EarningCallDao {
    @Query("SELECT * FROM earning_calls WHERE season = :season ORDER BY time ASC")
    fun getCallsBySeason(season: String): Flow<List<EarningCall>>

    @Query("SELECT * FROM earning_calls WHERE stockSymbol = :symbol AND season = :season LIMIT 1")
    suspend fun getCallBySymbolAndSeason(symbol: String, season: String): EarningCall?

    @Query("SELECT * FROM earning_calls WHERE id = :id LIMIT 1")
    suspend fun getCallById(id: Int): EarningCall?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(call: EarningCall)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(calls: List<EarningCall>)

    @Delete
    suspend fun delete(call: EarningCall)

    @Query("DELETE FROM earning_calls WHERE id = :id")
    suspend fun deleteById(id: Int)

    @Query("SELECT MAX(id) FROM earning_calls")
    suspend fun getMaxId(): Int?
}

@Dao
interface CompanyDao {
    @Query("SELECT * FROM companies WHERE sectorId = :sectorId")
    suspend fun getCompaniesBySector(sectorId: Int): List<Company>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(companies: List<Company>)
}

@Dao
interface SectorDao {
    @Query("SELECT * FROM sectors")
    suspend fun getAllSectors(): List<Sector>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(sectors: List<Sector>)
}

@Dao
interface StatusRadioDao {
    @Query("SELECT * FROM status_radio LIMIT 1")
    suspend fun getStatus(): StatusRadio?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(status: StatusRadio)
}