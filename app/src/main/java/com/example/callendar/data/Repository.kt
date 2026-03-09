package com.example.callendar.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class EarningCallRepository @Inject constructor(
    private val earningCallDao: EarningCallDao,
    private val supabaseClient: SupabaseClient
) {
    fun getCallsBySeason(season: String): Flow<List<EarningCall>> = flow {
        // First emit local data
        earningCallDao.getCallsBySeason(season).collect { localData ->
            emit(localData)
        }
        
        // Then fetch from remote and update local
        try {
            val remoteData = supabaseClient.getCalendars()
            earningCallDao.insertAll(remoteData)
        } catch (e: Exception) {
            // Handle error
        }
    }
    
    suspend fun getCallById(id: Int): EarningCall? {
        return earningCallDao.getCallById(id)
    }
    
    suspend fun insertCall(call: EarningCall) {
        try {
            supabaseClient.insertEarningCall(call)
            earningCallDao.insert(call)
        } catch (e: Exception) {
            throw e
        }
    }
    
    suspend fun deleteCall(id: Int) {
        try {
            supabaseClient.deleteEarningCall(id)
            earningCallDao.deleteById(id)
        } catch (e: Exception) {
            throw e
        }
    }
    
    suspend fun syncWithRemote() {
        try {
            val remoteData = supabaseClient.getCalendars()
            earningCallDao.insertAll(remoteData)
        } catch (e: Exception) {
            throw e
        }
    }
}