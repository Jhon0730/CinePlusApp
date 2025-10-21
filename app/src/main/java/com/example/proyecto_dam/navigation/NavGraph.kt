// com/example/proyecto_dam/navigation/NavGraph.kt
package com.example.proyecto_dam.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.proyecto_dam.ui.booking.BookingScreen
import com.example.proyecto_dam.ui.history.TicketHistoryScreen
import com.example.proyecto_dam.ui.home.HomeScreen
import com.example.proyecto_dam.ui.seatSelection.SeatSelectionScreen

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object SeatSelection : Screen("seat_selection/{movieTitle}")
    object Booking : Screen("booking/{movieTitle}/{seats}")
    object History : Screen("history")
}

@Composable
fun CinePlusNavGraph(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onMovieClick = { movieTitle ->
                    navController.navigate("${Screen.SeatSelection.route}/$movieTitle")
                },
                onHistoryClick = {
                    navController.navigate(Screen.History.route)
                }
            )
        }

        composable(
            route = "${Screen.SeatSelection.route}/{movieTitle}",
            arguments = listOf(navArgument("movieTitle") { defaultValue = "Película" })
        ) { backStackEntry ->
            val movieTitle = backStackEntry.arguments?.getString("movieTitle") ?: "Película"
            SeatSelectionScreen(
                movieTitle = movieTitle,
                onBack = { navController.popBackStack() },
                onConfirm = { selectedSeats ->
                    val seatsParam = selectedSeats.joinToString(",") // 👈 Esto es un String
                    navController.navigate("${Screen.Booking.route}/$movieTitle/$seatsParam")
                }
            )
        }

        composable(
            route = "${Screen.Booking.route}/{movieTitle}/{seats}",
            arguments = listOf(
                navArgument("movieTitle") { defaultValue = "Película" },
                navArgument("seats") { defaultValue = "" }
            )
        ) { backStackEntry ->
            val movieTitle = backStackEntry.arguments?.getString("movieTitle") ?: "Película"
            val seats = backStackEntry.arguments?.getString("seats")?.split(",") ?: emptyList()
            BookingScreen(
                movieTitle = movieTitle,
                seatIds = seats,
                onBack = { navController.popBackStack() },
                onPurchaseSuccess = {
                    navController.popBackStack(Screen.Home.route, inclusive = false)
                }
            )
        }

        composable(Screen.History.route) {
            TicketHistoryScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}