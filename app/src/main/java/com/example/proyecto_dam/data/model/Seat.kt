// com/example/proyecto_dam/data/model/Seat.kt
package com.example.proyecto_dam.data.model

enum class SeatStatus {
    AVAILABLE,
    SELECTED,
    OCCUPIED
}

data class Seat(
    val row: Char,
    val number: Int,
    var status: SeatStatus = SeatStatus.AVAILABLE
) {
    val id: String = "$row$number"
}