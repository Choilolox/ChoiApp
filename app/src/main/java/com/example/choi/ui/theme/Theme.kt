package com.example.choi.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

// Paleta de colores basada en el gato atigrado
val LightColors = lightColorScheme(
    primary = Color(0xFFD1C144),      // amarillo (ojos del gato)
    onPrimary = Color.White,
    secondary = Color(0xFF4D734D),    // verde pasto
    onSecondary = Color.White,
    background = Color(0xFFD9D9D6),   // gris claro
    surface = Color(0xFFA6A6A6),      // gris medio
    onBackground = Color(0xFF1F1F1F), // gris oscuro (texto)
    onSurface = Color(0xFF1F1F1F)
)

val AppShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp)
)

@Composable
fun ChoiTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
