package com.example.musicapp.ui.navigation

sealed class Screen(val route: String, val label: String) {
    object Search : Screen("search", "Search")
    object Library : Screen("library", "Library")
}
