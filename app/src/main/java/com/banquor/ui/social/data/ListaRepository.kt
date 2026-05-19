package com.banquor.ui.social.data

import com.banquor.ui.social.model.Lista

object ListaRepository {

    private val listas = mutableListOf<Lista>()

    fun obtenerListas(): List<Lista> = listas.toList().reversed()

    fun agregarLista(lista: Lista): Lista {
        val nuevoId = (listas.maxOfOrNull { it.id } ?: 0) + 1
        val nueva = lista.copy(id = nuevoId)
        listas.add(nueva)
        return nueva
    }
}