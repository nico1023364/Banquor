package com.banquor.ui.social.data

import com.banquor.R
import com.banquor.ui.social.model.HistoriaCompleta

object HistoriaRepository {

    private val historias = listOf(
        HistoriaCompleta(
            id = 1, usuario = "Elena Fisher",
            avatarRes = R.drawable.story_elena, tiempo = "Hace 2h",
            imagenRes = R.drawable.post_pizza,
            restauranteId = 1, restauranteNombre = "La Trattoria", restauranteRating = 4.8
        ),
        HistoriaCompleta(
            id = 2, usuario = "Marco",
            avatarRes = R.drawable.user_profile_placeholder, tiempo = "Hace 4h",
            imagenRes = R.drawable.post_dessert,
            restauranteId = 2, restauranteNombre = "Sweet Tooth", restauranteRating = 4.6
        ),
        HistoriaCompleta(
            id = 3, usuario = "Sofía",
            avatarRes = R.drawable.user_profile_placeholder, tiempo = "Hace 6h",
            imagenRes = R.drawable.post_pizza,
            restauranteId = 1, restauranteNombre = "La Trattoria", restauranteRating = 4.8
        )
    )

    fun obtenerHistoria(id: Int): HistoriaCompleta? = historias.firstOrNull { it.id == id }
    fun obtenerPorUsuario(usuario: String): HistoriaCompleta? =
        historias.firstOrNull { it.usuario.equals(usuario, ignoreCase = true) }
    fun obtenerTodas(): List<HistoriaCompleta> = historias
}