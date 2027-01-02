package com.example.taquenta.ui

import com.example.taquenta.modelo.Producto
import com.example.taquenta.modelo.Renglon
import com.example.taquenta.modelo.Seccion
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class TaquentaViewModelTest {

    private val pastor = Producto("Pastor", 22, Seccion.TACOS)
    private val refresco = Producto("Refresco", 30, Seccion.BEBIDAS)

    // JUnit crea la clase de nuevo para cada prueba, así que siempre empieza limpio.
    private val viewModel = TaquentaViewModel()

    private fun pedidoDe(numeroMesa: Int): List<Renglon> =
        viewModel.mesas.value.first { it.numero == numeroMesa }.pedido

    @Test
    fun alIniciar_haySeisMesasLibresYNingunaElegida() {
        assertEquals(listOf(1, 2, 3, 4, 5, 6), viewModel.mesas.value.map { it.numero })
        assertTrue(viewModel.mesas.value.all { it.pedido.isEmpty() })
        assertNull(viewModel.mesaElegida.value)
    }

    @Test
    fun agregarYQuitar_soloCambianEsaMesa() {
        viewModel.agregarProducto(1, pastor)
        viewModel.agregarProducto(1, pastor)
        viewModel.agregarProducto(2, refresco)
        viewModel.quitarProducto(1, pastor)

        assertEquals(listOf(Renglon(pastor, 1)), pedidoDe(1))
        assertEquals(listOf(Renglon(refresco, 1)), pedidoDe(2))
    }

    @Test
    fun cobrarMesaUno_noAfectaALaMesaDos() {
        viewModel.agregarProducto(1, pastor)
        viewModel.agregarProducto(2, refresco)

        viewModel.cobrar(1)

        assertTrue(pedidoDe(1).isEmpty())
        assertEquals(listOf(Renglon(refresco, 1)), pedidoDe(2))
    }

    private fun estaConfirmada(numeroMesa: Int): Boolean =
        viewModel.mesas.value.first { it.numero == numeroMesa }.confirmado

    @Test
    fun confirmarPedido_soloConfirmaEsaMesaYConservaElPedido() {
        viewModel.agregarProducto(1, pastor)
        viewModel.agregarProducto(2, refresco)

        viewModel.confirmarPedido(1)

        assertTrue(estaConfirmada(1))
        assertFalse(estaConfirmada(2))
        assertEquals(listOf(Renglon(pastor, 1)), pedidoDe(1))
    }

    @Test
    fun confirmarPedidoVacio_noConfirmaLaMesa() {
        viewModel.confirmarPedido(1)

        assertFalse(estaConfirmada(1))
    }

    @Test
    fun agregarDespuesDeConfirmar_sigueConfirmada() {
        viewModel.agregarProducto(1, pastor)
        viewModel.confirmarPedido(1)
        viewModel.agregarProducto(1, refresco)

        assertTrue(estaConfirmada(1))
    }

    @Test
    fun cobrarOVaciarElPedido_quitaLaConfirmacion() {
        viewModel.agregarProducto(1, pastor)
        viewModel.confirmarPedido(1)
        viewModel.cobrar(1)
        assertFalse(estaConfirmada(1))

        viewModel.agregarProducto(1, pastor)
        viewModel.confirmarPedido(1)
        viewModel.quitarProducto(1, pastor)
        assertFalse(estaConfirmada(1))
    }

    @Test
    fun elegirMesaYVolver_cambiaLaMesaElegida() {
        viewModel.elegirMesa(3)
        assertEquals(3, viewModel.mesaElegida.value)

        viewModel.volverAMesas()
        assertNull(viewModel.mesaElegida.value)
    }
}
