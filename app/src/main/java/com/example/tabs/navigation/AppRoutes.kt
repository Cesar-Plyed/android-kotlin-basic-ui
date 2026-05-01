package com.example.tabs.navigation

sealed class AppRoutes(val route: String) {
    object Tabs : AppRoutes("tabs")
    object Buttons : AppRoutes("buttons")
    object Inputs : AppRoutes("inputs")
    object Storage : AppRoutes("storage")
    object Sidebar : AppRoutes("sidebar")
}