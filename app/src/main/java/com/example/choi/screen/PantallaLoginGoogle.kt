package com.example.choi.screen

import android.app.Activity
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.choi.auth.GoogleAuthUiClient
import com.example.choi.ui.components.AppTopBar
import com.example.choi.viewmodel.SignInViewModel
import kotlinx.coroutines.launch

@Composable
fun PantallaLoginGoogle(onLoginExitoso: () -> Unit) {
    val context = LocalContext.current
    val activity = context as? Activity ?: return
    val viewModel: SignInViewModel = viewModel()
    val scope = rememberCoroutineScope()
    val googleAuthUiClient = remember { GoogleAuthUiClient(activity) }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartIntentSenderForResult()
    ) { result ->
        scope.launch {
            val success = result.data?.let { intent ->
                googleAuthUiClient.signInWithIntent(intent)
            } ?: false

            if (success) {
                viewModel.setUser(googleAuthUiClient.getUser())
                onLoginExitoso()
            } else {
                Log.e("PantallaLoginGoogle", "Fallo al autenticar con Firebase")
            }
        }
    }

    Scaffold(
        topBar = { AppTopBar("Iniciar sesión") }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = Alignment.Center
        ) {
            Button(
                onClick = {
                    scope.launch {
                        val intentSender = googleAuthUiClient.signIn()
                        if (intentSender != null) {
                            launcher.launch(IntentSenderRequest.Builder(intentSender).build())
                        } else {
                            Log.e("PantallaLoginGoogle", "IntentSender es nulo")
                        }
                    }
                }
            ) {
                Text("Iniciar sesión con Google")
            }
        }
    }
}
