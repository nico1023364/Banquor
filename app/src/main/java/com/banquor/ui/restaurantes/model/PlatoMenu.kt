package com.banquor.ui.restaurantes.model

data class PlatoMenu(
    val id: Int,
    val restauranteId: Int,
    val categoriaId: String,
    val nombre: String,
    val descripcion: String,
    val precio: String,
    val imagenRes: Int? = null
)