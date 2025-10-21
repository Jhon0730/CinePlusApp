// com/example/proyecto_dam/data/database/TicketDatabase.kt
package com.example.proyecto_dam.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.proyecto_dam.data.dao.TicketDao
import com.example.proyecto_dam.data.model.Ticket

@Database(
    entities = [Ticket::class],
    version = 1,
    exportSchema = false
)
abstract class TicketDatabase : RoomDatabase() {
    abstract fun ticketDao(): TicketDao
}