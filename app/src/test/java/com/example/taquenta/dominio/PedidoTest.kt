package com.example.taquenta.dominio

import com.example.taquenta.modelo.Producto
import com.example.taquenta.modelo.Renglon
import com.example.taquenta.modelo.Seccion
import org.junit.Assert.assertEquals
import org.junit.Test

class PedidoTest {

    private val pastor = Producto("Pastor", 22, Seccion.TACOS)
    private val refresco = Producto("Refresco", 30, Seccion.BEBIDAS)

    @Test
    fun agregarProductoNuevo_creaRenglonConCantidadUno() {
        val pedido = agregar(emptyList(), pastor)

        assertEquals(listOf(Renglon(pastor, 1)), pedido)
    }

    @Test
    fun agregarProductoRepetido_soloSubeSuCantidad() {
        val pedido = listOf(Renglon(pastor, 1), Renglon(refresco, 1))

        assertEquals(
            listOf(Renglon(pastor, 2), Renglon(refresco, 1)),
            agregar(pedido, pastor)
        )
    }

    @Test
    fun quitar_soloBajaLaCantidadDeEseProducto() {
        val pedido = listOf(Renglon(pastor, 3), Renglon(refresco, 1))

        assertEquals(
            listOf(Renglon(pastor, 2), Renglon(refresco, 1)),
            quitar(pedido, pastor)
        )
    }

    @Test
    fun quitarElUltimo_loSacaDelPedido() {
        val pedido = listOf(Renglon(pastor, 1), Renglon(refresco, 2))

        assertEquals(listOf(Renglon(refresco, 2)), quitar(pedido, pastor))
    }

    @Test
    fun quitarProductoQueNoEsta_noCambiaElPedido() {
        val pedido = listOf(Renglon(pastor, 1))

        assertEquals(pedido, quitar(pedido, refresco))
    }
}
