package com.example.taquenta

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.taquenta.ui.TaquentaViewModel
import com.example.taquenta.ui.mesas.MesasScreen
import com.example.taquenta.ui.pedido.PedidoScreen
import com.example.taquenta.ui.theme.TaquentaTheme

class MainActivity : ComponentActivity() {

    private val viewModel: TaquentaViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TaquentaTheme {
                val mesas by viewModel.mesas.collectAsState()
                val mesaElegida by viewModel.mesaElegida.collectAsState()
                val mesa = mesas.find { it.numero == mesaElegida }

                if (mesa == null) {
                    MesasScreen(mesas = mesas, onElegirMesa = { viewModel.elegirMesa(it) })
                } else {
                    BackHandler { viewModel.volverAMesas() }

                    PedidoScreen(
                        mesa = mesa,
                        onAtras = { viewModel.volverAMesas() },
                        onAgregar = { producto -> viewModel.agregarProducto(mesa.numero, producto) },
                        onQuitar = { producto -> viewModel.quitarProducto(mesa.numero, producto) },
                        onConfirmarPedido = {
                            viewModel.confirmarPedido(mesa.numero)
                            viewModel.volverAMesas()
                        },
                        onCobrar = {
                            viewModel.cobrar(mesa.numero)
                            viewModel.volverAMesas()
                        }
                    )
                }
            }
        }
    }
}
