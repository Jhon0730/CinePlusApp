// com/example/proyecto_dam/data/repository/TicketRepository.kt
package com.example.proyecto_dam.data.repository

import com.example.proyecto_dam.data.dao.TicketDao
import com.example.proyecto_dam.data.model.Ticket
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class TicketRepository @Inject constructor(
    private val ticketDao: TicketDao
) {
    fun getAllTickets(): Flow<List<Ticket>> = ticketDao.getAllTickets()

    suspend fun saveTicket(ticket: Ticket) = ticketDao.insertTicket(ticket)
}