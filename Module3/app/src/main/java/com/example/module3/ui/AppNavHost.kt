package com.example.module3.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

private const val HOME = "Home"
private const val DETAILS = "Details"

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    Scaffold { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = HOME,
            modifier = Modifier.padding(innerPadding),
        ) {
            composable(HOME) {
                HomeScreen(
                    onDetails = { navController.navigate(DETAILS) },
                )
            }

            composable(DETAILS) {
                DetailsScreen(
                    onBack = { navController.popBackStack() },
                )
            }
        }
    }
}