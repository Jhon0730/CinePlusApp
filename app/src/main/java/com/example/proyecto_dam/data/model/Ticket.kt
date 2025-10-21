// com/example/proyecto_dam/data/model/Ticket.kt
package com.example.proyecto_dam.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.text.SimpleDateFormat
import java.util.*

@Entity(tableName = "tickets")
data class Ticket(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val movieTitle: String,
    val seatIds: String, // Guardamos como "A1,A2,B3"
    val purchaseDate: String = getCurrentDateTime(),
    val totalPrice: Double
)

fun getCurrentDateTime(): String {
    val formatter = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
    return formatter.format(Date())
}
