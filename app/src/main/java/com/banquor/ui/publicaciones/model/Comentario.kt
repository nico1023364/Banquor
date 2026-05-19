package com.banquor.ui.publicaciones.model

data class Comentario(
    val id: Int,
    val usuario: String,
    val avatarRes: Int,
    val tiempo: String,
    val texto: String,
    val likes: Int,
    val likeMarcado: Boolean = false
)