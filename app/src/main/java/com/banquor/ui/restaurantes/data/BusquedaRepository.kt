package com.banquor.ui.principal.data.busqueda

import com.banquor.ui.principal.model.busqueda.BusquedaReciente
import com.banquor.ui.restaurantes.model.CategoriaFiltro

object BusquedaRepository {

    private val recientes = mutableListOf(
        BusquedaReciente(1, "Pizzerías cerca de mí"),
        BusquedaReciente(2, "Cafeterías con Wi-Fi"),
        BusquedaReciente(3, "Casa de Pasta")
    )

    private val categoriasPopulares = listOf(
        CategoriaFiltro("mexicana", "Mexicana"),
        CategoriaFiltro("japonesa", "Japonesa"),
        CategoriaFiltro("italiana", "Italiana"),
        CategoriaFiltro("china", "China"),
        CategoriaFiltro("francesa", "Francesa"),
        CategoriaFiltro("postres", "Postres")
    )

    private val cocinasFiltro = listOf(
        "Americana", "China", "Francesa", "India", "Tailandesa",
        "Italiana", "Japonesa", "Mexicana", "Mediterránea", "Postres"
    )

    private val caracteristicasFiltro = listOf(
        "Wi-Fi", "Estacionamiento", "Pet-friendly", "Terraza", "Delivery", "Veggie"
    )

    private val rangosPrecioFiltro = listOf("\$", "\$\$", "\$\$\$", "\$\$\$\$")

    fun obtenerRecientes(): List<BusquedaReciente> = recientes.toList()
    fun obtenerCategoriasPopulares(): List<CategoriaFiltro> = categoriasPopulares.map { it.copy() }
    fun obtenerCocinasFiltro(): List<String> = cocinasFiltro
    fun obtenerCaracteristicasFiltro(): List<String> = caracteristicasFiltro
    fun obtenerRangosPrecioFiltro(): List<String> = rangosPrecioFiltro

    fun agregarReciente(texto: String) {
        val limpio = texto.trim()
        if (limpio.isBlank()) return
        // Evitar duplicados
        recientes.removeAll { it.texto.equals(limpio, ignoreCase = true) }
        val nuevoId = (recientes.maxOfOrNull { it.id } ?: 0) + 1
        recientes.add(0, BusquedaReciente(nuevoId, limpio))
        // Solo guardar los últimos 5
        while (recientes.size > 5) recientes.removeAt(recientes.size - 1)
    }

    fun eliminarReciente(id: Int) {
        recientes.removeAll { it.id == id }
    }
}