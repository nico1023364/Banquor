package com.banquor.ui.perfil.model

data class FiltroGuardado(
    val id: TipoGuardado,
    val nombre: String,
    var seleccionado: Boolean = false
)