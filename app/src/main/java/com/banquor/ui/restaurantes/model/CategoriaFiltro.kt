package com.banquor.ui.restaurantes.model

data class CategoriaFiltro(
    val id: String,
    val nombre: String,
    var seleccionada: Boolean = false
)