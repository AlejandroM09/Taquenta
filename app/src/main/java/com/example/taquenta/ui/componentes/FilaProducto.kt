package com.example.taquenta.ui.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.taquenta.modelo.Producto
import com.example.taquenta.ui.theme.Cafe
import com.example.taquenta.ui.theme.CafeClaro
import com.example.taquenta.ui.theme.Linea
import com.example.taquenta.ui.theme.Negro

@Composable
fun FilaProducto(
    producto: Producto,
    cantidad: Int,
    onAgregar: () -> Unit,
    onQuitar: () -> Unit
) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(producto.nombre, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
                Text("$${producto.precio}", fontSize = 15.sp, color = Cafe)
            }
            BotonCuadrado("−", "Quitar ${producto.nombre}", Linea, onQuitar)
            Text(
                text = "$cantidad",
                modifier = Modifier.padding(horizontal = 14.dp),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            BotonCuadrado("+", "Agregar ${producto.nombre}", CafeClaro, onAgregar)
        }
        HorizontalDivider(color = Linea)
    }
}

@Composable
private fun BotonCuadrado(signo: String, descripcion: String, fondo: Color, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(48.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(fondo)
            .clickable(onClickLabel = descripcion, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(signo, fontSize = 24.sp, color = Negro)
    }
}