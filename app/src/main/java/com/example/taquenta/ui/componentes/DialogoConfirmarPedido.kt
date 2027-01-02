package com.example.taquenta.ui.componentes

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.taquenta.dominio.calcularTotal
import com.example.taquenta.modelo.Renglon
import com.example.taquenta.ui.theme.BeigeClaro
import com.example.taquenta.ui.theme.Cafe
import com.example.taquenta.ui.theme.Linea
import com.example.taquenta.ui.theme.Negro

@Composable
fun DialogoConfirmarPedido(
    numeroMesa: Int,
    pedido: List<Renglon>,
    onConfirmar: () -> Unit,
    onCancelar: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onCancelar,
        title = { Text("Pedido de la mesa $numeroMesa") },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                pedido.forEach { renglon ->
                    RenglonResumen(
                        texto = "${renglon.cantidad} × ${renglon.producto.nombre}",
                        importe = renglon.cantidad * renglon.producto.precio
                    )
                }
                HorizontalDivider(color = Linea)
                RenglonResumen("Total", calcularTotal(pedido), FontWeight.Bold)
            }
        },
        confirmButton = {
            Button(onClick = onConfirmar) { Text("Confirmar pedido") }
        },
        dismissButton = {
            TextButton(onClick = onCancelar) { Text("Corregir", color = Cafe) }
        },
        containerColor = BeigeClaro,
        titleContentColor = Negro,
        textContentColor = Negro
    )
}

@Composable
private fun RenglonResumen(texto: String, importe: Int, grosor: FontWeight = FontWeight.Normal) {
    Row(Modifier.fillMaxWidth()) {
        Text(texto, Modifier.weight(1f), fontSize = 17.sp, fontWeight = grosor)
        Text("$$importe", fontSize = 17.sp, fontWeight = grosor)
    }
}
