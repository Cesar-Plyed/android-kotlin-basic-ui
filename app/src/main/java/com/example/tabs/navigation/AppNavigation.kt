package com.example.tabs.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tabs.screen.ButtonsScreen
import com.example.tabs.screen.InputsScreen
import com.example.tabs.screen.SidebarScreen
import com.example.tabs.screen.StorageScreen
import com.example.tabs.screen.TabsScreen

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppRoutes.Tabs.route
    ) {
        composable(AppRoutes.Tabs.route) {
            TabsScreen(navController)
        }
        composable(AppRoutes.Buttons.route) {
            ButtonsScreen(navController)
        }
        composable(AppRoutes.Inputs.route) {
            InputsScreen(navController)
        }
        composable(AppRoutes.Storage.route) {
            StorageScreen(navController)
        }
        composable(AppRoutes.Sidebar.route) {
            SidebarScreen(navController)
        }
    }
}