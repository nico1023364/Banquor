package com.banquor.ui.principal.model.feed

data class Publicacion(
    val id: Int,
    val restauranteId: Int,
    val avatarRes: Int,
    val usuario: String,
    val restaurante: String,
    val tiempo: String,
    val imagenRes: Int,
    val rating: String,
    val likes: Int,
    val comentarios: Int,
    val descripcion: String
)