package com.example.taquenta.dominio

import com.example.taquenta.modelo.Producto
import com.example.taquenta.modelo.Renglon
import com.example.taquenta.modelo.Seccion
import org.junit.Assert.assertEquals
import org.junit.Test

class CuentaTest {

    private val pastor = Producto("Pastor", 22, Seccion.TACOS)
    private val refresco = Producto("Refresco", 30, Seccion.BEBIDAS)

    @Test
    fun pedidoVacio_debeCero() {
        assertEquals(0, calcularTotal(emptyList()))
    }

    @Test
    fun cincoPastorYDosRefrescos_deben170() {
        val pedido = listOf(Renglon(pastor, 5), Renglon(refresco, 2))

        assertEquals(170, calcularTotal(pedido))
    }
}
