package com.example.proyecto_dam.ui.booking

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingScreen(
    movieTitle: String,
    seatIds: List<String>,
    onBack: () -> Unit,
    onPurchaseSuccess: () -> Unit,
    viewModel: BookingViewModel = viewModel()
) {
    val isSaving by viewModel.isSaving.collectAsState()
    val saveSuccess by viewModel.saveSuccess.collectAsState()

    // Si la compra fue exitosa, notificamos al padre
    LaunchedEffect(saveSuccess) {
        if (saveSuccess) {
            onPurchaseSuccess()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Confirmar compra") },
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Película", style = MaterialTheme.typography.labelMedium)
                    Text(movieTitle, style = MaterialTheme.typography.titleLarge)

                    Spacer(modifier = Modifier.height(12.dp))

                    Text("Asientos", style = MaterialTheme.typography.labelMedium)
                    Text(seatIds.joinToString(", "), style = MaterialTheme.typography.titleMedium)

                    Spacer(modifier = Modifier.height(12.dp))

                    val totalPrice = seatIds.size * 8.5
                    Text("Total: $${"%.2f".format(totalPrice)}", style = MaterialTheme.typography.titleLarge)
                }
            }

            Button(
                onClick = { viewModel.purchaseTicket(movieTitle, seatIds) },
                enabled = !isSaving,
                modifier = Modifier.fillMaxWidth()
            ) {
                if (isSaving) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.onPrimary, strokeWidth = 2.dp)
                } else {
                    Text("Confirmar compra")
                }
            }

            if (saveSuccess) {
                Text(
                    text = "¡Compra exitosa! Tus entradas están guardadas.",
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}
