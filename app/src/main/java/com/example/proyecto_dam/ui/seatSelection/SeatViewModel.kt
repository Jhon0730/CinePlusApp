// com/example/proyecto_dam/ui/seatselection/SeatViewModel.kt
package com.example.proyecto_dam.ui.seatSelection

import androidx.lifecycle.ViewModel
import com.example.proyecto_dam.data.model.Seat
import com.example.proyecto_dam.data.model.SeatStatus
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class SeatViewModel @Inject constructor() : ViewModel() {

    private val _seats = MutableStateFlow<List<Seat>>(emptyList())
    val seats: StateFlow<List<Seat>> = _seats

    private val _selectedSeats = MutableStateFlow<List<Seat>>(emptyList())
    val selectedSeats: StateFlow<List<Seat>> = _selectedSeats

    init {
        loadSeats()
    }

    private fun loadSeats() {
        // Simulamos una sala con filas A-E y asientos 1-8
        val allSeats = mutableListOf<Seat>()
        for (row in 'A'..'E') {
            for (num in 1..8) {
                val status = if ((row == 'B' && num in 3..5) || (row == 'D' && num == 7)) {
                    SeatStatus.OCCUPIED
                } else {
                    SeatStatus.AVAILABLE
                }
                allSeats.add(Seat(row, num, status))
            }
        }
        _seats.value = allSeats
    }

    fun toggleSeat(seatId: String) {
        val currentSeats = _seats.value.toMutableList()
        val selectedIndex = currentSeats.indexOfFirst { it.id == seatId }

        if (selectedIndex != -1) {
            val seat = currentSeats[selectedIndex]
            if (seat.status == SeatStatus.AVAILABLE) {
                // Seleccionar
                val updatedSeat = seat.copy(status = SeatStatus.SELECTED)
                currentSeats[selectedIndex] = updatedSeat
                _seats.value = currentSeats

                // Actualizar lista de seleccionados
                val newSelected = _selectedSeats.value.toMutableList()
                newSelected.add(updatedSeat)
                _selectedSeats.value = newSelected

            } else if (seat.status == SeatStatus.SELECTED) {
                // Deseleccionar
                val updatedSeat = seat.copy(status = SeatStatus.AVAILABLE)
                currentSeats[selectedIndex] = updatedSeat
                _seats.value = currentSeats

                // Quitar de seleccionados
                val newSelected = _selectedSeats.value.filter { it.id != seatId }
                _selectedSeats.value = newSelected
            }
        }
    }

    fun clearSelection() {
        val resetSeats = _seats.value.map { seat ->
            if (seat.status == SeatStatus.SELECTED) {
                seat.copy(status = SeatStatus.AVAILABLE)
            } else {
                seat
            }
        }
        _seats.value = resetSeats
        _selectedSeats.value = emptyList()
    }
}