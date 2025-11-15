package com.example.arch_appmovil

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class VistaModelo : ViewModel() {
    private val estado = MutableStateFlow(EstadoUI())
    val ui = estado as StateFlow<EstadoUI>

    fun recibir(accion: Accion) {
        when (accion) {
            is Accion.Cargar -> {
                estado.value = EstadoUI(
                    listado = List(3) { Elemento(nombre = "Dato ${it + 1}") }
                )
            }
            is Accion.CambiarFavorito -> {
                estado.update { actual ->
                    actual.copy(
                        listado = actual.listado.mapIndexed { idx, elem ->
                            if (idx == accion.indice) elem.copy(favorito = !elem.favorito) else elem
                        }
                    )
                }
            }
        }
    }
}
