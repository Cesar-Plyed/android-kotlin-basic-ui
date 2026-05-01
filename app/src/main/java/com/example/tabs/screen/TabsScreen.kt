package com.example.tabs.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCard
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.tabs.screen.tabs.CardTab
import com.example.tabs.screen.tabs.ExploreTab
import com.example.tabs.screen.tabs.HomeTab
import com.example.tabs.screen.tabs.ProfileTab

@Composable
fun TabsScreen(navController: NavController) {
    val tabs = listOf(
        Pair("Home", Icons.Default.Home),
        Pair("Explore", Icons.Default.Search),
        Pair("Profile", Icons.Default.Person),
        Pair("Card", Icons.Filled.AddCard)
    )
    var tabSeleccionada by remember { mutableStateOf(0) }

    Column(modifier = Modifier.fillMaxSize()) {

        TabRow(selectedTabIndex = tabSeleccionada) {
            tabs.forEachIndexed { index, (titulo, icono) ->
                Tab(
                    selected = tabSeleccionada == index,
                    onClick = { tabSeleccionada = index },
                    text = { Text(titulo) },
                    icon = { Icon(icono, contentDescription = titulo) }
                )
            }
        }

        // Contenido según tab seleccionada
        when (tabSeleccionada) {
            0 -> HomeTab(navController)
            1 -> ExploreTab()
            2 -> ProfileTab()
            3 -> CardTab(navController)
        }
    }
}