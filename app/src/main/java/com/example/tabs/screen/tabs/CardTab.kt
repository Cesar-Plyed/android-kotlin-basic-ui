package com.example.tabs.screen.tabs

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController

@Composable
fun CardTab(navController: NavController) {
    Text("Ten 5 peso", modifier = Modifier, Color.Red)
}