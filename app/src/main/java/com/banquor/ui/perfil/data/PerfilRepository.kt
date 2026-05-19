package com.banquor.ui.perfil.data

import com.banquor.R
import com.banquor.ui.perfil.model.CampoEditablePerfil
import com.banquor.ui.perfil.model.EstadisticaPerfil
import com.banquor.ui.perfil.model.PerfilUsuario
import com.banquor.ui.perfil.model.PublicacionPerfil

object PerfilRepository {

    private var perfilActual = PerfilUsuario(
        nombre = "Jessica Miller",
        username = "@jessicam",
        email = "jessica.m@ejemplo.com",
        bio = "Descripcion test",
        sitioWeb = "",
        ubicacion = "Ciudad de México",
        avatarRes = R.drawable.user_profile_placeholder,
        estadisticas = listOf(
            EstadisticaPerfil("42", "Reseñas"),
            EstadisticaPerfil("1.2k", "Seguidores"),
            EstadisticaPerfil("350", "Siguiendo")
        ),
        publicaciones = listOf(
            PublicacionPerfil(1, R.drawable.post_pizza),
            PublicacionPerfil(2, R.drawable.post_dessert),
            PublicacionPerfil(3, R.drawable.post_pizza),
            PublicacionPerfil(4, R.drawable.post_dessert),
            PublicacionPerfil(5, R.drawable.post_pizza),
            PublicacionPerfil(6, R.drawable.post_dessert)
        )
    )

    fun obtenerPerfil(): PerfilUsuario {
        return perfilActual.copy(
            estadisticas = perfilActual.estadisticas.toList(),
            publicaciones = perfilActual.publicaciones.toList()
        )
    }

    fun obtenerCamposEditar(): MutableList<CampoEditablePerfil> {
        return mutableListOf(
            CampoEditablePerfil(
                key = "nombre",
                label = "Nombre",
                value = perfilActual.nombre
            ),
            CampoEditablePerfil(
                key = "username",
                label = "Nombre de usuario",
                value = perfilActual.username
            ),
            CampoEditablePerfil(
                key = "bio",
                label = "Bio",
                value = perfilActual.bio,
                multilinea = true
            ),
            CampoEditablePerfil(
                key = "sitioWeb",
                label = "Sitio web",
                value = perfilActual.sitioWeb,
                hint = "https://"
            ),
            CampoEditablePerfil(
                key = "ubicacion",
                label = "Ubicación",
                value = perfilActual.ubicacion
            )
        )
    }

    fun actualizarPerfil(campos: List<CampoEditablePerfil>) {
        val mapa = campos.associate { it.key to it.value.trim() }

        perfilActual = perfilActual.copy(
            nombre = mapa["nombre"].orEmpty(),
            username = mapa["username"].orEmpty(),
            bio = mapa["bio"].orEmpty(),
            sitioWeb = mapa["sitioWeb"].orEmpty(),
            ubicacion = mapa["ubicacion"].orEmpty()
        )
    }
}