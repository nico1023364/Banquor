package com.banquor.ui.publicaciones.model

data class PublicacionDetalle(
    val id: Int,
    val restauranteId: Int,
    val restaurante: String,
    val usuario: String,
    val avatarRes: Int,
    val tiempo: String,
    val imagenRes: Int,
    val likes: Int,
    val comentariosCount: Int,
    val descripcion: String,
    val comentarios: List<Comentario>
)