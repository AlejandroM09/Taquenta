package com.example.taquenta.modelo

data class Mesa(
    val numero: Int,
    val pedido: List<Renglon> = emptyList(),
    val confirmado: Boolean = false
)