package com.example.droid5

sealed class AppRoutes(val route: String) {
    object Home : AppRoutes("home")
    object Details : AppRoutes("details")
}