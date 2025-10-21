// com/example/proyecto_dam/ui/booking/BookingViewModel.kt
package com.example.proyecto_dam.ui.booking

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyecto_dam.data.model.Ticket
import com.example.proyecto_dam.data.repository.TicketRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BookingViewModel @Inject constructor(
    private val ticketRepository: TicketRepository
) : ViewModel() {

    private val _isSaving = MutableStateFlow(false)
    val isSaving: StateFlow<Boolean> = _isSaving

    private val _saveSuccess = MutableStateFlow(false)
    val saveSuccess: StateFlow<Boolean> = _saveSuccess

    fun purchaseTicket(movieTitle: String, seatIds: List<String>) {
        viewModelScope.launch {
            _isSaving.value = true
            try {
                val totalPrice = seatIds.size * 8.5 // $8.50 por asiento
                val ticket = Ticket(
                    movieTitle = movieTitle,
                    seatIds = seatIds.joinToString(","),
                    totalPrice = totalPrice
                )
                ticketRepository.saveTicket(ticket)
                _saveSuccess.value = true
            } catch (e: Exception) {
                _saveSuccess.value = false
            } finally {
                _isSaving.value = false
            }
        }
    }

    fun resetSuccess() {
        _saveSuccess.value = false
    }
}