package com.example.choi.auth

import android.app.Activity
import android.content.Intent
import android.content.IntentSender
import android.util.Log
import com.google.android.gms.auth.api.identity.BeginSignInRequest
import com.google.android.gms.auth.api.identity.Identity
import com.google.android.gms.auth.api.identity.SignInClient
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.tasks.await

class GoogleAuthUiClient(
    private val activity: Activity
) {
    private val oneTapClient: SignInClient = Identity.getSignInClient(activity)
    private val auth: FirebaseAuth = Firebase.auth

    private val signInRequest = BeginSignInRequest.builder()
        .setGoogleIdTokenRequestOptions(
            BeginSignInRequest.GoogleIdTokenRequestOptions.builder()
                .setSupported(true)
                .setServerClientId("226088994236-qlvdikcd18m6rqidnj0hiseihsd18je3.apps.googleusercontent.com") // ✅ CORRECTO
                .setFilterByAuthorizedAccounts(false)
                .build()
        )
        .setAutoSelectEnabled(true)
        .build()

    suspend fun signIn(): IntentSender? {
        return try {
            oneTapClient.beginSignIn(signInRequest).await().pendingIntent.intentSender
        } catch (e: Exception) {
            Log.e("GoogleAuthUiClient", "Error al iniciar sesión: ${e.localizedMessage}")
            null
        }
    }

    suspend fun signInWithIntent(intent: Intent): Boolean {
        return try {
            val credential = oneTapClient.getSignInCredentialFromIntent(intent)
            val googleIdToken = credential.googleIdToken
            val firebaseCredential = GoogleAuthProvider.getCredential(googleIdToken, null)
            auth.signInWithCredential(firebaseCredential).await()
            true
        } catch (e: Exception) {
            Log.e("GoogleAuthUiClient", "Error autenticando con Firebase: ${e.localizedMessage}")
            false
        }
    }

    fun signOut() {
        auth.signOut()
        oneTapClient.signOut()
    }

    fun getUser() = auth.currentUser
}
