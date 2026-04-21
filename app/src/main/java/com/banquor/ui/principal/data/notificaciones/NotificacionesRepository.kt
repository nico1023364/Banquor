package com.banquor.ui.principal.data.notificaciones

import com.banquor.R
import com.banquor.ui.principal.model.notificaciones.Notificacion
import com.banquor.ui.principal.model.notificaciones.TipoNotificacion

object NotificacionesRepository {

    fun obtenerNotificaciones(): List<Notificacion> {
        return listOf(
            Notificacion(
                id = 1,
                emisor = "Marco Rossi",
                mensaje = "le dio me gusta a tu reseña de La Trattoria",
                tiempo = "2m",
                avatarRes = R.drawable.user_profile_placeholder,
                tipo = TipoNotificacion.LIKE,
                leida = false
            ),
            Notificacion(
                id = 2,
                emisor = "Sarah Jenkins",
                mensaje = "comentó: “¡Esto se ve increíble! 🤩”",
                tiempo = "1h",
                avatarRes = R.drawable.user_profile_placeholder,
                tipo = TipoNotificacion.COMMENT,
                leida = false
            ),
            Notificacion(
                id = 3,
                emisor = "Alex Chen",
                mensaje = "comenzó a seguirte",
                tiempo = "3h",
                avatarRes = R.drawable.user_profile_placeholder,
                tipo = TipoNotificacion.FOLLOW,
                leida = true
            ),
            Notificacion(
                id = 4,
                emisor = "Banquor App",
                mensaje = "¡Nuevo lugar de sushi abrió cerca de ti!",
                tiempo = "5h",
                avatarRes = R.mipmap.ic_launcher_round,
                tipo = TipoNotificacion.LOCATION,
                leida = true
            ),
            Notificacion(
                id = 5,
                emisor = "Elena Fisher",
                mensaje = "le dio me gusta a tu foto",
                tiempo = "1d",
                avatarRes = R.drawable.user_profile_placeholder,
                tipo = TipoNotificacion.LIKE,
                leida = true
            )
        )
    }
}