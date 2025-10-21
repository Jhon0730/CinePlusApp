// com/example/proyecto_dam/ui/seatselection/SeatSelectionScreen.kt
package com.example.proyecto_dam.ui.seatSelection

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import com.example.proyecto_dam.data.model.Seat
import com.example.proyecto_dam.data.model.SeatStatus

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SeatSelectionScreen(
    movieTitle: String,
    onBack: () -> Unit,
    onConfirm: (List<String>) -> Unit,
    viewModel: SeatViewModel = viewModel()
) {
    val seats by viewModel.seats.collectAsState()
    val selectedSeats by viewModel.selectedSeats.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Seleccionar asientos") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(imageVector = Icons.Filled.ArrowBack, contentDescription = "Atrás")
                    }
                }
            )
        },
        bottomBar = {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Película: $movieTitle",
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "Asientos seleccionados: ${selectedSeats.size}")
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        OutlinedButton(onClick = { viewModel.clearSelection() }) {
                            Text("Limpiar")
                        }
                        Button(
                            onClick = { onConfirm(selectedSeats.map { it.id.toString() }) },
                            enabled = selectedSeats.isNotEmpty()
                        ) {
                            Text("Confirmar (${selectedSeats.size})")
                        }
                    }
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(40.dp)
                    .background(Color.Gray.copy(alpha = 0.3f), RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text("PANTALLA", fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(24.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                LegendItem("Disponible", MaterialTheme.colorScheme.primary)
                LegendItem("Ocupado", Color.Gray)
                LegendItem("Seleccionado", MaterialTheme.colorScheme.secondary)
            }

            Spacer(modifier = Modifier.height(16.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(8),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(seats) { seat ->
                    SeatItem(
                        seat = seat,
                        onToggle = { viewModel.toggleSeat(seat.id) }
                    )
                }
            }
        }
    }
}

@Composable
fun LegendItem(label: String, color: Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(16.dp)
                .background(color, RoundedCornerShape(4.dp))
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(text = label, fontSize = 12.sp)
    }
}

@Composable
fun SeatItem(seat: Seat, onToggle: () -> Unit) {
    val color = when (seat.status) {
        SeatStatus.AVAILABLE -> MaterialTheme.colorScheme.primary
        SeatStatus.SELECTED -> MaterialTheme.colorScheme.secondary
        SeatStatus.OCCUPIED -> Color.Gray
    }

    val clickable = seat.status != SeatStatus.OCCUPIED

    Box(
        modifier = Modifier
            .size(32.dp)
            .background(
                color = if (clickable) color else color.copy(alpha = 0.5f),
                shape = RoundedCornerShape(4.dp)
            )
            .then(if (clickable) Modifier.clickable { onToggle() } else Modifier),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "${seat.number}",
            color = if (seat.status == SeatStatus.OCCUPIED) Color.Black else Color.White,
            fontSize = 8.sp
        )
    }
}
