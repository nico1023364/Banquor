package com.banquor.ui.perfil.model

data class PreguntaFrecuente(
    val id: Int,
    val pregunta: String,
    val respuesta: String,
    var expandida: Boolean = false
)