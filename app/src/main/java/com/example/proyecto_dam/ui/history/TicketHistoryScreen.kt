package com.example.proyecto_dam.ui.history


import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.proyecto_dam.data.model.Ticket
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TicketHistoryScreen(
    onBack: () -> Unit
) {
    val viewModel: TicketHistoryViewModel = viewModel()
    val tickets by viewModel.tickets.collectAsState(emptyList())

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mis entradas") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "Atrás"
                        )
                    }
                }
            )
        }
    ) { padding ->
        if (tickets.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("No tienes entradas compradas aún")
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(16.dp)
            ) {
                items(tickets) { ticket ->
                    TicketItem(ticket = ticket)
                }
            }
        }
    }
}

@Composable
fun TicketItem(ticket: Ticket) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = ticket.movieTitle,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text("Asientos: ${ticket.seatIds}")
            Spacer(modifier = Modifier.height(4.dp))
            Text("Total: $${"%.2f".format(ticket.totalPrice)}")

            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Fecha: ${formatDateSafe(ticket.purchaseDate)}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

/**
 * Formatea la fecha solo si la API lo permite.
 * Evita errores en minSdk < 26
 */
fun formatDateSafe(dateString: String): String {
    return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        try {
            val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")
            val date = LocalDateTime.parse(dateString)
            date.format(formatter)
        } catch (e: Exception) {
            dateString.take(10)
        }
    } else {
        // En versiones menores, mostramos solo parte del string
        dateString.take(10)
    }
}
