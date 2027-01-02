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

    private val _mesas = MutableStateFlow((1..6).map { Mesa(numero = it) })

    val mesas: StateFlow<List<Mesa>> = _mesas.asStateFlow()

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

    fun confirmarPedido(numeroMesa: Int) {
        _mesas.update { mesas ->
            mesas.map { mesa ->
                if (mesa.numero == numeroMesa) mesa.copy(confirmado = mesa.pedido.isNotEmpty()) else mesa
            }
        }
    }

    fun cobrar(numeroMesa: Int) {
        cambiarPedido(numeroMesa) { emptyList() }
    }

    private fun cambiarPedido(numeroMesa: Int, cambio: (List<Renglon>) -> List<Renglon>) {
        _mesas.update { mesas ->
            mesas.map { mesa ->
                if (mesa.numero == numeroMesa) {
                    val pedido = cambio(mesa.pedido)
                    // Si el pedido queda vacío, la mesa vuelve a empezar sin confirmar.
                    mesa.copy(pedido = pedido, confirmado = mesa.confirmado && pedido.isNotEmpty())
                } else {
                    mesa
                }
            }
        }
    }
}
