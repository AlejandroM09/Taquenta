package com.example.taquenta.ui.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.taquenta.dominio.calcularTotal
import com.example.taquenta.modelo.Mesa
import com.example.taquenta.ui.theme.BeigeClaro
import com.example.taquenta.ui.theme.Cafe
import com.example.taquenta.ui.theme.CafeClaro
import com.example.taquenta.ui.theme.Linea
import com.example.taquenta.ui.theme.Negro

@Composable
fun TarjetaMesa(mesa: Mesa, onClick: () -> Unit) {
    val ocupada = mesa.pedido.isNotEmpty()
    val fondo = if (ocupada) CafeClaro else BeigeClaro
    val borde = if (ocupada) CafeClaro else Linea
    val colorTexto = if (ocupada) Negro else Cafe
    val forma = RoundedCornerShape(16.dp)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(forma)
            .background(fondo)
            .border(1.dp, borde, forma)
            .clickable(onClickLabel = "Abrir pedido", onClick = onClick)
            .padding(16.dp)
    ) {
        Text("Mesa", color = colorTexto, fontSize = 15.sp)
        Text(
            text = "${mesa.numero}",
            color = colorTexto,
            fontSize = 40.sp,
            lineHeight = 48.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = if (ocupada) "$${calcularTotal(mesa.pedido)}" else "Libre",
            color = colorTexto,
            fontSize = 17.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}
