package com.banquor.ui.mensajes.data

import com.banquor.ui.mensajes.model.UsuarioSeguidor

object SeguidoresRepository {

    private val seguidores = mutableListOf(
        UsuarioSeguidor(1, "Marco Rossi", "@marcorossi", true),
        UsuarioSeguidor(2, "Sarah Jenkins", "@sarahj", false),
        UsuarioSeguidor(3, "Alex Chen", "@alexchen", true),
        UsuarioSeguidor(4, "Elena Fisher", "@elenaf", false),
        UsuarioSeguidor(5, "María López", "@marialop", true),
        UsuarioSeguidor(6, "Carlos Mendez", "@carlosm", false)
    )

    private val siguiendo = mutableListOf(
        UsuarioSeguidor(1, "Marco Rossi", "@marcorossi", true),
        UsuarioSeguidor(3, "Alex Chen", "@alexchen", true),
        UsuarioSeguidor(5, "María López", "@marialop", true),
        UsuarioSeguidor(7, "Diego Ramírez", "@diegor", true),
        UsuarioSeguidor(8, "Lucía Torres", "@luciat", true)
    )

    fun obtenerSeguidores(): List<UsuarioSeguidor> = seguidores.toList()
    fun obtenerSiguiendo(): List<UsuarioSeguidor> = siguiendo.toList()
    fun totalSeguidores(): Int = seguidores.size
    fun totalSiguiendo(): Int = siguiendo.size

    fun buscar(query: String, enSeguidores: Boolean): List<UsuarioSeguidor> {
        val base = if (enSeguidores) seguidores else siguiendo
        if (query.isBlank()) return base.toList()
        val q = query.trim().lowercase()
        return base.filter {
            it.nombre.lowercase().contains(q) || it.username.lowercase().contains(q)
        }
    }

    fun toggleSeguir(usuarioId: Int) {
        val idxS = seguidores.indexOfFirst { it.id == usuarioId }
        if (idxS >= 0) {
            seguidores[idxS] = seguidores[idxS].copy(siguiendo = !seguidores[idxS].siguiendo)
        }
    }
}