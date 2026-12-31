package com.example.taquenta.ui.mesas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.taquenta.dominio.calcularTotal
import com.example.taquenta.modelo.Mesa
import com.example.taquenta.ui.componentes.PanelNegro
import com.example.taquenta.ui.componentes.TarjetaMesa
import com.example.taquenta.ui.theme.Beige
import com.example.taquenta.ui.theme.Cafe
import com.example.taquenta.ui.theme.Negro

@Composable
fun MesasScreen(mesas: List<Mesa>, onElegirMesa: (Int) -> Unit) {
    Column(Modifier.fillMaxSize().background(Beige)) {

        // 1. Encabezado
        Column(Modifier.statusBarsPadding().padding(start = 20.dp, top = 20.dp, end = 20.dp)) {
            Text("Taquenta", color = Negro, fontSize = 32.sp, fontWeight = FontWeight.Bold)
            Text("Toca una mesa para tomar su pedido", color = Cafe, fontSize = 15.sp)
        }

        // 2. Las mesas, en 2 columnas
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(20.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(mesas) { mesa ->
                TarjetaMesa(mesa = mesa, onClick = { onElegirMesa(mesa.numero) })
            }
        }

        // 3. Panel negro con lo que falta por cobrar
        PanelPorCobrar(
            ocupadas = mesas.count { it.pedido.isNotEmpty() },
            total = mesas.sumOf { calcularTotal(it.pedido) }
        )
    }
}

@Composable
private fun PanelPorCobrar(ocupadas: Int, total: Int) {
    PanelNegro {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("Por cobrar", color = Beige, fontSize = 17.sp)
                Text(
                    text = if (ocupadas == 1) "1 mesa ocupada" else "$ocupadas mesas ocupadas",
                    color = Beige,
                    fontSize = 15.sp
                )
            }
            Text("$$total", color = Beige, fontSize = 36.sp, fontWeight = FontWeight.Bold)
        }
    }
}
