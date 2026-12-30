package com.example.taquenta.dominio

import com.example.taquenta.modelo.Renglon

fun calcularTotal(pedido: List<Renglon>): Int {
    return pedido.sumOf { it.cantidad * it.producto.precio }
}