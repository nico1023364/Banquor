package com.banquor.ui.principal.model.notificaciones

enum class TipoNotificacion {
    LIKE,
    COMMENT,
    FOLLOW,
    LOCATION
}

data class Notificacion(
    val id: Int,
    val emisor: String,
    val mensaje: String,
    val tiempo: String,
    val avatarRes: Int,
    val tipo: TipoNotificacion,
    val leida: Boolean = false
)