package com.banquor.ui.social.model

data class Lista(
    val id: Int,
    val nombre: String,
    val descripcion: String,
    val fotoPortadaRes: Int = 0,
    val fotoPortadaUri: String? = null,
    val esPublica: Boolean = true,
    val restauranteIds: List<Int> = emptyList()
)