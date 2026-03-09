package com.example.callendar.di

import android.content.Context
import com.example.callendar.data.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return AppDatabase.getDatabase(context)
    }
    
    @Provides
    fun provideEarningCallDao(database: AppDatabase): EarningCallDao {
        return database.earningCallDao()
    }
    
    @Provides
    fun provideCompanyDao(database: AppDatabase): CompanyDao {
        return database.companyDao()
    }
    
    @Provides
    fun provideSectorDao(database: AppDatabase): SectorDao {
        return database.sectorDao()
    }
    
    @Provides
    fun provideStatusRadioDao(database: AppDatabase): StatusRadioDao {
        return database.statusRadioDao()
    }
    
    @Provides
    @Singleton
    fun provideEarningCallRepository(
        earningCallDao: EarningCallDao
    ): EarningCallRepository {
        return EarningCallRepository(earningCallDao, SupabaseClient)
    }
}