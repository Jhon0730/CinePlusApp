// com/example/proyecto_dam/di/DatabaseModule.kt
package com.example.proyecto_dam.di

import android.content.Context
import androidx.room.Room
import com.example.proyecto_dam.data.database.TicketDatabase
import com.example.proyecto_dam.data.dao.TicketDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): TicketDatabase {
        return Room.databaseBuilder(
            context,
            TicketDatabase::class.java,
            "ticket_database"
        ).build()
    }

    @Provides
    @Singleton
    fun provideTicketDao(database: TicketDatabase): TicketDao {
        return database.ticketDao()
    }
}