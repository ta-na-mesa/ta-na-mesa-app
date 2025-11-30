package com.mila.tanamesa.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.mila.tanamesa.AppDestinations

import com.mila.tanamesa.home.HomeScreen

@Composable
    fun AppNavHost(
        navController: NavHostController,
        startDestination: AppDestinations,
        modifier: Modifier
    ) {
        NavHost(
            navController = navController,
            startDestination = startDestination.route,
        ) {
            AppDestinations.entries.forEach { destination ->
                composable(destination.route) {
                    when (destination) {
                        AppDestinations.HOME -> HomeScreen()
                        AppDestinations.PROMOCOES -> TODO()
                        AppDestinations.PEDIDOS -> TODO()
                        AppDestinations.PERFIL -> TODO()
                    }
                }
            }
        }
    }
