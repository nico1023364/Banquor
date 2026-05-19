package com.banquor.ui.restaurantes.model

data class Restaurante(
    val id: Int,
    val nombre: String,
    val subtitulo: String,
    val cocina: String = "",
    val rangoPrecio: String = "$$",
    val rating: Double = 0.0,
    val totalResenas: Int = 0,
    val distancia: String = "",
    val distanciaKm: Double = 0.0,
    val telefono: String = "",
    val direccion: String = "",
    val abierto: Boolean = true,
    val imagenPortadaRes: Int = 0,
    val imagenPortadaUri: String? = null,
    val fotosUri: List<String> = emptyList(),
    val latitud: Double = 19.4326,
    val longitud: Double = -99.1332,
    val caracteristicas: List<String> = emptyList()
)