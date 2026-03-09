package com.example.callendar.data

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.Assert.*
import java.util.Date

@RunWith(AndroidJUnit4::class)
class EarningCallDaoTest {
    private lateinit var database: AppDatabase
    private lateinit var dao: EarningCallDao

    @Before
    fun setup() {
        database = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            AppDatabase::class.java
        ).build()
        dao = database.earningCallDao()
    }

    @After
    fun teardown() {
        database.close()
    }

    @Test
    fun insertAndRetrieveEarningCall() = runBlocking {
        val call = EarningCall(
            id = 1,
            season = "2Q24",
            stockSymbol = "AAPL",
            time = Date().time,
            link = "https://example.com",
            createdAt = System.currentTimeMillis(),
            updatedAt = System.currentTimeMillis()
        )

        dao.insert(call)
        val retrieved = dao.getCallById(1)

        assertNotNull(retrieved)
        assertEquals(call.stockSymbol, retrieved?.stockSymbol)
    }

    @Test
    fun deleteEarningCall() = runBlocking {
        val call = EarningCall(
            id = 1,
            season = "2Q24",
            stockSymbol = "GOOGL",
            time = Date().time,
            link = "https://example.com",
            createdAt = System.currentTimeMillis(),
            updatedAt = System.currentTimeMillis()
        )

        dao.insert(call)
        dao.deleteById(1)
        val retrieved = dao.getCallById(1)

        assertNull(retrieved)
    }
}