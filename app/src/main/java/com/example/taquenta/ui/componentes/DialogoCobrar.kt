package com.example.taquenta.ui.componentes

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import com.example.taquenta.ui.theme.BeigeClaro
import com.example.taquenta.ui.theme.Cafe
import com.example.taquenta.ui.theme.Negro

@Composable
fun DialogoCobrar(
    numeroMesa: Int,
    total: Int,
    onConfirmar: () -> Unit,
    onCancelar: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onCancelar,
        title = { Text("¿Cobrar $$total?") },
        text = { Text("La mesa $numeroMesa queda libre y su pedido se borra.") },
        confirmButton = {
            Button(onClick = onConfirmar) { Text("Sí, ya pagaron") }
        },
        dismissButton = {
            TextButton(onClick = onCancelar) { Text("Todavía no", color = Cafe) }
        },
        containerColor = BeigeClaro,
        titleContentColor = Negro,
        textContentColor = Cafe
    )
}
