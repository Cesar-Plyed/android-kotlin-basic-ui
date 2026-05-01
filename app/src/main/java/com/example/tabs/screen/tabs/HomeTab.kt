package com.example.tabs.screen.tabs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.tabs.navigation.AppRoutes

@Composable
fun HomeTab(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Home", style = MaterialTheme.typography.headlineMedium)
        Button(onClick = { navController.navigate(AppRoutes.Inputs.route) }) {
            Text("Ir a Inputs")
        }
        Button(onClick = { navController.navigate(AppRoutes.Storage.route) }) {
            Text("Ir a Storage")
        }
        Button(onClick = { navController.navigate(AppRoutes.Buttons.route) }) {
            Text("Ir a Buttons")
        }
        Button(onClick = { navController.navigate(AppRoutes.Sidebar.route) }) {
            Text("Ir a Sidebar")
        }
    }
}