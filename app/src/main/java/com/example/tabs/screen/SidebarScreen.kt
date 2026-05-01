package com.example.tabs.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.tabs.navigation.AppRoutes
import kotlinx.coroutines.launch

@Composable
fun SidebarScreen(navController: NavController) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            // El contenido del sidebar
            SidebarContent(
                onItemClick = { titulo ->
                    when (titulo) {
                        "Home" -> navController.navigate(AppRoutes.Tabs.route)
                    }
                    scope.launch { drawerState.close() }
                }
            )
        }
    ) {
        // El contenido principal de la pantalla
        SidebarMainContent(
            onOpenDrawer = { scope.launch { drawerState.open() } }
        )
    }
}

@Composable
fun SidebarContent(onItemClick: (String) -> Unit) {
    val items = listOf(
        Pair("Home", Icons.Default.Home),
        Pair("Perfil", Icons.Default.Person),
        Pair("Configuración", Icons.Default.Settings),
        Pair("Cerrar sesión", Icons.Default.ExitToApp)
    )
    var itemSeleccionado by remember { mutableStateOf("Home") }

    ModalDrawerSheet {
        // Header
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                Icons.Default.Person,
                contentDescription = null,
                modifier = Modifier.size(56.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Text("Juan Pérez", style = MaterialTheme.typography.titleMedium)
            Text("juan@correo.com", style = MaterialTheme.typography.bodySmall)
        }

        HorizontalDivider()

        Spacer(modifier = Modifier.height(8.dp))

        // Items del menú
        items.forEach { (titulo, icono) ->
            NavigationDrawerItem(
                icon = { Icon(icono, contentDescription = titulo) },
                label = { Text(titulo) },
                selected = itemSeleccionado == titulo,
                onClick = {
                    itemSeleccionado = titulo
                    onItemClick(titulo)
                },
                modifier = Modifier.padding(horizontal = 12.dp)
            )
        }
    }
}

@Composable
fun SidebarMainContent(onOpenDrawer: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mi App") },
                navigationIcon = {
                    IconButton(onClick = onOpenDrawer) {
                        Icon(Icons.Default.Menu, contentDescription = "Abrir menú")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Toca el ícono de arriba para abrir el sidebar")
        }
    }
}