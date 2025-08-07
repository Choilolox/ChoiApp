package com.example.choi.network

import com.example.choi.model.Mensaje
import com.google.firebase.firestore.FirebaseFirestore

object FirebaseHelper {
    private val db = FirebaseFirestore.getInstance()

    fun enviarMensaje(
        mensaje: Mensaje,
        onSuccess: () -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        val chatId = generarChatId(mensaje.emisorId, mensaje.receptorId)
        db.collection("chats")
            .document(chatId)
            .collection("mensajes")
            .add(mensaje)
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener { onFailure(it) }
    }

    // Esta función solo se usa internamente, por eso la dejamos como private
    private fun generarChatId(user1: String, user2: String): String {
        return if (user1 < user2) "$user1-$user2" else "$user2-$user1"
    }
}
