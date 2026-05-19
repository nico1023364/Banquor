package com.banquor.ui.social.model

data class HistoriaCompleta(
    val id: Int,
    val usuario: String,
    val avatarRes: Int,
    val tiempo: String,
    val imagenRes: Int,
    val restauranteId: Int,
    val restauranteNombre: String,
    val restauranteRating: Double
)