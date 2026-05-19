package com.banquor.ui.publicaciones.data

import com.banquor.R
import com.banquor.ui.publicaciones.model.Comentario
import com.banquor.ui.publicaciones.model.PublicacionDetalle

object PublicacionRepository {

    private val publicaciones = mutableListOf(
        PublicacionDetalle(
            id = 1,
            restauranteId = 1,
            restaurante = "La Trattoria",
            usuario = "Elena Fisher",
            avatarRes = R.drawable.user_profile_placeholder,
            tiempo = "2h",
            imagenRes = R.drawable.post_pizza,
            likes = 124,
            comentariosCount = 18,
            descripcion = "¡La mejor pizza de la ciudad! La masa es absolutamente perfecta, crujiente por fuera y suave por dentro. Los ingredientes son súper frescos. Definitivamente volveré pronto. 🍕✨",
            comentarios = listOf(
                Comentario(1, "Marco Rossi", R.drawable.user_profile_placeholder, "Hace 8m", "¡Se ve increíble! Tengo que ir este fin de semana.", 5),
                Comentario(2, "Sarah J.", R.drawable.user_profile_placeholder, "Hace 30m", "Fui la semana pasada, ¡es genial! Prueba también el tiramisú.", 3),
                Comentario(3, "Alex C.", R.drawable.user_profile_placeholder, "Hace 1h", "¿Aceptan reservaciones o hay que hacer fila?", 1)
            )
        ),
        PublicacionDetalle(
            id = 2,
            restauranteId = 2,
            restaurante = "Sweet Tooth",
            usuario = "Marco Rossi",
            avatarRes = R.drawable.user_profile_placeholder,
            tiempo = "5h",
            imagenRes = R.drawable.post_dessert,
            likes = 87,
            comentariosCount = 9,
            descripcion = "Un postre increíble, muy recomendado para los amantes de lo dulce. La textura está perfecta y el sabor delicioso. 🍰",
            comentarios = listOf(
                Comentario(4, "Elena Fisher", R.drawable.user_profile_placeholder, "Hace 12m", "Se ve buenísimo 😍", 4),
                Comentario(5, "Luis P.", R.drawable.user_profile_placeholder, "Hace 40m", "Necesito probarlo ya.", 2)
            )
        )
    )

    fun obtenerPublicacion(publicacionId: Int): PublicacionDetalle {
        return publicaciones.firstOrNull { it.id == publicacionId } ?: publicaciones.first()
    }

    fun agregarComentario(publicacionId: Int, texto: String, usuario: String = "Tú"): Comentario? {
        val idx = publicaciones.indexOfFirst { it.id == publicacionId }
        if (idx < 0) return null
        val pub = publicaciones[idx]
        val nuevoId = (pub.comentarios.maxOfOrNull { it.id } ?: 0) + 1
        val nuevo = Comentario(
            id = nuevoId,
            usuario = usuario,
            avatarRes = R.drawable.user_profile_placeholder,
            tiempo = "Ahora",
            texto = texto,
            likes = 0
        )
        val nuevaLista = listOf(nuevo) + pub.comentarios
        publicaciones[idx] = pub.copy(
            comentarios = nuevaLista,
            comentariosCount = pub.comentariosCount + 1
        )
        return nuevo
    }
}