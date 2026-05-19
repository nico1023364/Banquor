package com.banquor.ui.principal.model.busqueda

data class FiltrosBusqueda(
    val cocinas: List<String> = emptyList(),
    val rangosPrecio: List<String> = emptyList(),
    val distanciaMaximaKm: Double = 5.0,
    val calificacionMinima: Int = 0,
    val caracteristicas: List<String> = emptyList(),
    val soloAbiertos: Boolean = false
) {
    fun estaVacio(): Boolean =
        cocinas.isEmpty() && rangosPrecio.isEmpty() &&
                distanciaMaximaKm >= 5.0 && calificacionMinima == 0 &&
                caracteristicas.isEmpty() && !soloAbiertos
}