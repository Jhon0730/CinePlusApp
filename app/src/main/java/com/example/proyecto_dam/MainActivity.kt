package com.example.proyecto_dam

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import com.example.proyecto_dam.navigation.CinePlusNavGraph
import com.example.proyecto_dam.ui.theme.ProyectoDamTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ProyectoDamTheme {
                CinePlusMainApp()
            }
        }
    }
}

@Composable
fun CinePlusMainApp() {
    val navController = rememberNavController()
    CinePlusNavGraph(navController = navController)
}
