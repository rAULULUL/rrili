package com.example.callendar.data

import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.from
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

object SupabaseClient {
    private const val SUPABASE_URL = "https://your-project.supabase.co"
    private const val SUPABASE_KEY = "your-anon-key"

    val client: SupabaseClient by lazy {
        createSupabaseClient(SUPABASE_URL, SUPABASE_KEY) {
            install(Postgrest) {
                // Configuration
            }
            httpConfig {
                install(ContentNegotiation) {
                    json(Json {
                        ignoreUnknownKeys = true
                        isLenient = true
                    })
                }
            }
        }
    }

    suspend fun getCalendars(): List<EarningCall> {
        return try {
            client.from("earningcalls").select().decodeList()
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun insertEarningCall(call: EarningCall) {
        client.from("earningcalls").insert(call)
    }

    suspend fun deleteEarningCall(id: Int) {
        client.from("earningcalls").delete {
            filter { eq("id", id) }
        }
    }

    suspend fun getStatusRadio(): List<StatusRadio> {
        return try {
            client.from("statusradio").select().decodeList()
        } catch (e: Exception) {
            emptyList()
        }
    }
}