package com.example.taquenta.ui.pedido

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.taquenta.dominio.calcularTotal
import com.example.taquenta.modelo.Mesa
import com.example.taquenta.modelo.Producto
import com.example.taquenta.modelo.Seccion
import com.example.taquenta.modelo.menu
import com.example.taquenta.ui.componentes.DialogoCobrar
import com.example.taquenta.ui.componentes.DialogoConfirmarPedido
import com.example.taquenta.ui.componentes.FilaProducto
import com.example.taquenta.ui.componentes.PanelNegro
import com.example.taquenta.ui.theme.Beige
import com.example.taquenta.ui.theme.Cafe

@Composable
fun PedidoScreen(
    mesa: Mesa,
    onAtras: () -> Unit,
    onAgregar: (Producto) -> Unit,
    onQuitar: (Producto) -> Unit,
    onConfirmarPedido: () -> Unit,
    onCobrar: () -> Unit
) {
    val total = calcularTotal(mesa.pedido)
    var mostrarDialogo by rememberSaveable { mutableStateOf(false) }

    Column(Modifier.fillMaxSize().background(Beige)) {

        Column(Modifier.statusBarsPadding().padding(horizontal = 20.dp)) {
            TextButton(onClick = onAtras) { Text("← Mesas", color = Cafe) }
            Text("Mesa ${mesa.numero}", fontSize = 32.sp, fontWeight = FontWeight.Bold)
        }

        Column(
            Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(20.dp)
        ) {
            Seccion.entries.forEach { seccion ->
                Text(
                    text = nombreDe(seccion),
                    modifier = Modifier.padding(top = 12.dp),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Cafe
                )
                menu.filter { it.seccion == seccion }.forEach { producto ->
                    val renglon = mesa.pedido.find { it.producto == producto }
                    FilaProducto(
                        producto = producto,
                        cantidad = renglon?.cantidad ?: 0,
                        onAgregar = { onAgregar(producto) },
                        onQuitar = { onQuitar(producto) }
                    )
                }
            }
        }

        PanelTotal(
            total = total,
            textoBoton = if (mesa.confirmado) "Cobrar y liberar mesa" else "Tomar orden",
            onClick = { mostrarDialogo = true }
        )
    }

    if (mostrarDialogo) {
        if (mesa.confirmado) {
            DialogoCobrar(
                numeroMesa = mesa.numero,
                total = total,
                onConfirmar = {
                    mostrarDialogo = false
                    onCobrar()
                },
                onCancelar = { mostrarDialogo = false }
            )
        } else {
            DialogoConfirmarPedido(
                numeroMesa = mesa.numero,
                pedido = mesa.pedido,
                onConfirmar = {
                    mostrarDialogo = false
                    onConfirmarPedido()
                },
                onCancelar = { mostrarDialogo = false }
            )
        }
    }
}

@Composable
private fun PanelTotal(total: Int, textoBoton: String, onClick: () -> Unit) {
    PanelNegro {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Total", Modifier.weight(1f), color = Beige, fontSize = 17.sp)
            Text("$$total", color = Beige, fontSize = 36.sp, fontWeight = FontWeight.Bold)
        }
        Button(
            onClick = onClick,
            modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp),
            enabled = total > 0,
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                disabledContainerColor = Cafe,
                disabledContentColor = Beige
            )
        ) {
            Text(textoBoton, fontSize = 17.sp)
        }
    }
}

private fun nombreDe(seccion: Seccion): String {
    return when (seccion) {
        Seccion.TACOS -> "Tacos"
        Seccion.ANTOJOS -> "Antojos"
        Seccion.BEBIDAS -> "Bebidas"
    }
}