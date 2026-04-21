package com.banquor.ui.perfil.model

data class CampoEditablePerfil(
    val key: String,
    val label: String,
    var value: String,
    val hint: String = "",
    val multilinea: Boolean = false
)