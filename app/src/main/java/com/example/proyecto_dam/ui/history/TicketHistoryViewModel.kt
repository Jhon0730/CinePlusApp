// com/example/proyecto_dam/ui/history/TicketHistoryViewModel.kt
package com.example.proyecto_dam.ui.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyecto_dam.data.model.Ticket
import com.example.proyecto_dam.data.repository.TicketRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class TicketHistoryViewModel @Inject constructor(
    private val ticketRepository: TicketRepository
) : ViewModel() {

    val tickets: StateFlow<List<Ticket>> = ticketRepository.getAllTickets()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
}