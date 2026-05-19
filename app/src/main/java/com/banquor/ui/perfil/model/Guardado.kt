package com.banquor.ui.perfil.model

enum class TipoGuardado {
    RESTAURANTE,
    RESENA,
    LISTA
}

enum class EstadoGuardado {
    VISITADO,
    PENDIENTE
}

data class Guardado(
    val id: Int,
    val restauranteId: Int = 0,
    val tipo: TipoGuardado,
    val nombre: String,
    val categoria: String,
    val rating: String,
    val estado: EstadoGuardado,
    val imagenRes: Int = 0
)