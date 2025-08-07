package com.example.choi.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.choi.screen.HomeScreen
import com.example.choi.screen.PantallaLoginGoogle
import com.example.choi.screen.ChatScreen
import com.example.choi.screen.ListaUsuariosScreen

@Composable
fun AppNavigation(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("login") {
            PantallaLoginGoogle(
                onLoginExitoso = {
                    navController.navigate("home") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }
        composable("home") {
            HomeScreen(navController = navController)
        }
        composable("usuarios") {
            ListaUsuariosScreen(navController = navController)
        }
        composable("chat/{uid}") { backStackEntry ->
            val receptorId = backStackEntry.arguments?.getString("uid") ?: return@composable
            ChatScreen(receptorId = receptorId)
        }
    }
}
