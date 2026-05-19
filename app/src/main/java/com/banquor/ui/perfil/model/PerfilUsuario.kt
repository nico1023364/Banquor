package com.banquor.ui.perfil.model

data class PerfilUsuario(
    val nombre: String,
    val username: String,
    val email: String = "",
    val bio: String,
    val sitioWeb: String,
    val ubicacion: String,
    val avatarRes: Int,
    val estadisticas: List<EstadisticaPerfil>,
    val publicaciones: List<PublicacionPerfil>
)