package com.example.taquenta

import com.example.taquenta.dominio.calcularTotal
import com.example.taquenta.modelo.Producto
import com.example.taquenta.modelo.Renglon
import com.example.taquenta.modelo.Seccion
import org.junit.Test

import org.junit.Assert.*

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {
    @Test
    fun mesaUno_debe170() {
        val pastor = Producto("Pastor", 22, Seccion.TACOS)
        val refresco = Producto("Refresco", 30, Seccion.BEBIDAS)

        val pedido = listOf(
            Renglon(pastor, 5),
            Renglon(refresco, 2)
        )

        assertEquals(170, calcularTotal(pedido))
    }
}