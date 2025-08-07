package com.example.choi.model

data class Mensaje(
    val id: String = "",
    val texto: String = "",
    val emisorId: String = "",
    val receptorId: String = "",
    val timestamp: Long = System.currentTimeMillis()
)
