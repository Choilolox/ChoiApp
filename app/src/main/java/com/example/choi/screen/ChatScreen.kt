package com.example.choi.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.choi.model.Mensaje
import com.example.choi.network.FirebaseHelper
import com.example.choi.ui.components.AppTopBar
import com.google.firebase.auth.FirebaseAuth

@Composable
fun ChatScreen(receptorId: String) {
    val auth = FirebaseAuth.getInstance()
    val emisorId = auth.currentUser?.uid ?: return
    var texto by remember { mutableStateOf("") }

    Scaffold(
        topBar = { AppTopBar("Chat") }
    ) { padding ->
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(16.dp)) {
            Text("Chateando con: $receptorId", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(20.dp))
            Row {
                BasicTextField(
                    value = texto,
                    onValueChange = { texto = it },
                    modifier = Modifier
                        .weight(1f)
                        .padding(8.dp)
                        .height(56.dp)
                )
                Button(onClick = {
                    if (texto.isNotBlank()) {
                        val mensaje = Mensaje(
                            texto = texto,
                            emisorId = emisorId,
                            receptorId = receptorId
                        )
                        FirebaseHelper.enviarMensaje(
                            mensaje,
                            onSuccess = { texto = "" },
                            onFailure = { /* manejar error */ }
                        )
                    }
                }) {
                    Text("Enviar")
                }
            }
        }
    }
}
