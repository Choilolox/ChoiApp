package com.example.choi.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.choi.ui.components.AppTopBar

@Composable
fun HomeScreen(navController: NavController) {
    Scaffold(
        topBar = { AppTopBar(title = "Inicio") }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    "¡Sesión iniciada con éxito!",
                    style = MaterialTheme.typography.headlineMedium
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text("Bienvenido a Choi")
                Spacer(modifier = Modifier.height(32.dp))

                Button(
                    onClick = { navController.navigate("usuarios") },
                    modifier = Modifier
                        .fillMaxWidth(0.8f)
                        .height(60.dp)
                ) {
                    Text("Ir a la lista de usuarios", style = MaterialTheme.typography.titleMedium)
                }
            }
        }
    }
}
