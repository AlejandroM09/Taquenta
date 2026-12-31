package com.example.taquenta.ui

import androidx.lifecycle.ViewModel
import com.example.taquenta.dominio.agregar
import com.example.taquenta.dominio.quitar
import com.example.taquenta.modelo.Mesa
import com.example.taquenta.modelo.Producto
import com.example.taquenta.modelo.Renglon
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class TaquentaViewModel : ViewModel() {

    // Privado: solo el ViewModel puede cambiar las mesas.
    private val _mesas = MutableStateFlow((1..6).map { Mesa(numero = it) })

    // Público: las pantallas solo pueden leerlas.
    val mesas: StateFlow<List<Mesa>> = _mesas.asStateFlow()

    // Número de la mesa abierta. null = se muestra la pantalla de mesas.
    private val _mesaElegida = MutableStateFlow<Int?>(null)
    val mesaElegida: StateFlow<Int?> = _mesaElegida.asStateFlow()

    fun elegirMesa(numeroMesa: Int) {
        _mesaElegida.value = numeroMesa
    }

    fun volverAMesas() {
        _mesaElegida.value = null
    }

    fun agregarProducto(numeroMesa: Int, producto: Producto) {
        cambiarPedido(numeroMesa) { pedido -> agregar(pedido, producto) }
    }

    fun quitarProducto(numeroMesa: Int, producto: Producto) {
        cambiarPedido(numeroMesa) { pedido -> quitar(pedido, producto) }
    }

    fun cobrar(numeroMesa: Int) {
        cambiarPedido(numeroMesa) { emptyList() }
    }

    // Cambia el pedido de una sola mesa y deja las demás igual.
    private fun cambiarPedido(numeroMesa: Int, cambio: (List<Renglon>) -> List<Renglon>) {
        _mesas.update { mesas ->
            mesas.map { mesa ->
                if (mesa.numero == numeroMesa) mesa.copy(pedido = cambio(mesa.pedido)) else mesa
            }
        }
    }
}
