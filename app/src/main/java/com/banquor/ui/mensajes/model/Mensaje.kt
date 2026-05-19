package com.banquor.ui.mensajes.model

data class Mensaje(
    val id: Int,
    val texto: String,
    val esMio: Boolean,
    val tiempo: String,
    val tipo: TipoMensaje = TipoMensaje.TEXTO,
    val restauranteId: Int? = null,
    val restauranteNombre: String? = null,
    val restauranteRating: Double? = null,
    val restauranteCategoria: String? = null,
    val restauranteImagenRes: Int = 0
)

enum class TipoMensaje { TEXTO, RESTAURANTE }