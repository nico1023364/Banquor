package com.banquor.ui.restaurantes.model

data class Resena(
    val id: Int,
    val restauranteId: Int,
    val usuario: String,
    val avatarRes: Int,
    val rating: Int,
    val texto: String,
    val tiempo: String = "",
    val likes: Int = 0,
    val fotosRes: List<Int> = emptyList(),
    val fotosUri: List<String> = emptyList()
)