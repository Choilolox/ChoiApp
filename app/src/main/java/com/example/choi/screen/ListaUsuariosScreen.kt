package com.example.choi.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.choi.model.Usuario
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.example.choi.ui.components.AppTopBar

@Composable
fun ListaUsuariosScreen(navController: NavController) {
    val currentUser = FirebaseAuth.getInstance().currentUser?.uid
    var usuarios by remember { mutableStateOf<List<Usuario>>(emptyList()) }

    LaunchedEffect(true) {
        FirebaseFirestore.getInstance().collection("usuarios")
            .get()
            .addOnSuccessListener { result ->
                usuarios = result.documents.mapNotNull { it.toObject(Usuario::class.java) }
                    .filter { it.uid != currentUser }
            }
    }

    Scaffold(
        topBar = { AppTopBar("Usuarios") }
    ) { padding ->
        Column(modifier = Modifier
            .padding(padding)
            .padding(16.dp)) {
            Text("Usuarios disponibles para chatear:", style = MaterialTheme.typography.headlineSmall)
            Spacer(modifier = Modifier.height(16.dp))

            usuarios.forEach { usuario ->
                Text(
                    text = usuario.nombre,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            navController.navigate("chat/${usuario.uid}")
                        }
                        .padding(8.dp)
                )
                Divider()
            }
        }
    }
}
