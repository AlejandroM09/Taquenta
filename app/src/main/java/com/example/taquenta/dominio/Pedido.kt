package com.example.taquenta.dominio

import com.example.taquenta.modelo.Producto
import com.example.taquenta.modelo.Renglon

fun agregar(pedido: List<Renglon>, producto: Producto): List<Renglon> {
    val renglon = pedido.find { it.producto == producto }

    if (renglon == null) {
        return pedido + Renglon(producto, 1)
    }

    return pedido.map {
        if (it.producto == producto) it.copy(cantidad = it.cantidad + 1) else it
    }
}

fun quitar(pedido: List<Renglon>, producto: Producto): List<Renglon> {
    return pedido
        .map {
            if (it.producto == producto) it.copy(cantidad = it.cantidad - 1) else it
        }
        .filter { it.cantidad > 0 }
}