package com.alejandro.taquenta.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import com.example.taquenta.ui.theme.Beige
import com.example.taquenta.ui.theme.BeigeClaro
import com.example.taquenta.ui.theme.Cafe
import com.example.taquenta.ui.theme.CafeClaro
import com.example.taquenta.ui.theme.Linea
import com.example.taquenta.ui.theme.Negro

private val Colores = lightColorScheme(
    primary = CafeClaro,
    onPrimary = Negro,
    background = Beige,
    onBackground = Negro,
    surface = BeigeClaro,
    onSurface = Negro,
    onSurfaceVariant = Cafe,
    outline = Linea
)

@Composable
fun TaquentaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = Colores,
        typography = Typography,
        content = content
    )
}