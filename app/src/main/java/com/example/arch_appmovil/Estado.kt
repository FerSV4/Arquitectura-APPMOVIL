package com.example.arch_appmovil

data class EstadoUI(
    val listado: List<Elemento> = emptyList()
)

data class Elemento(
    val nombre: String,
    val favorito: Boolean = false
)
