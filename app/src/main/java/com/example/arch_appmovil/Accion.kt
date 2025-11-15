package com.example.arch_appmovil

sealed class Accion {
    object Cargar : Accion()
    data class CambiarFavorito(val indice: Int) : Accion()
}
