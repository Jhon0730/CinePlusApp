// com/example/proyecto_dam/data/dao/TicketDao.kt
package com.example.proyecto_dam.data.dao

import androidx.room.*
import com.example.proyecto_dam.data.model.Ticket
import kotlinx.coroutines.flow.Flow

@Dao
interface TicketDao {
    @Query("SELECT * FROM tickets ORDER BY purchaseDate DESC")
    fun getAllTickets(): Flow<List<Ticket>>

    @Insert
    suspend fun insertTicket(ticket: Ticket)

    @Query("DELETE FROM tickets")
    suspend fun clearAll()
}