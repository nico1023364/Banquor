package com.banquor.ui.mensajes.data

import com.banquor.R
import com.banquor.ui.mensajes.model.Conversacion
import com.banquor.ui.mensajes.model.Mensaje
import com.banquor.ui.mensajes.model.TipoMensaje

object MensajeRepository {

    private val conversaciones = mutableListOf(
        Conversacion(1, "Marco Rossi", "@marcorossi", "¡Sí! Vamos el viernes 🍕", "2m", true),
        Conversacion(2, "Sarah Jenkins", "@sarahj", "Te envié la ubicación", "1h", false),
        Conversacion(3, "Foodies CDMX", "@foodiescdmx", "Alex: ¿Alguien ha ido a...", "5h", true),
        Conversacion(4, "Elena Fisher", "@elenaf", "¡Gracias por la recomendación!", "1d", false),
        Conversacion(5, "Alex Chen", "@alexchen", "📷 Foto", "2d", false)
    )

    private val mensajesPorConversacion = mutableMapOf<Int, MutableList<Mensaje>>().apply {
        put(1, mutableListOf(
            Mensaje(1, "¡Hola! ¿Has probado el nuevo restaurante en Condesa?", false, "10:42 AM"),
            Mensaje(2, "¡No! ¿Cuál? Cuéntame 👀", true, "10:43 AM"),
            Mensaje(3, "Se llama Casa Oaxaca, la comida es increíble", false, "10:44 AM"),
            Mensaje(
                4, "", false, "10:44 AM",
                tipo = TipoMensaje.RESTAURANTE,
                restauranteNombre = "Casa Oaxaca",
                restauranteRating = 4.9,
                restauranteCategoria = "Mexicana",
                restauranteImagenRes = R.drawable.post_pizza
            ),
            Mensaje(5, "¡Se ve genial! ¿Vamos el viernes?", true, "10:45 AM"),
            Mensaje(6, "¡Sí! Vamos el viernes 🍕", false, "10:46 AM")
        ))
    }

    fun obtenerConversaciones(): List<Conversacion> = conversaciones.toList()

    fun buscarConversaciones(query: String): List<Conversacion> {
        if (query.isBlank()) return obtenerConversaciones()
        val q = query.trim().lowercase()
        return conversaciones.filter {
            it.nombreUsuario.lowercase().contains(q) ||
                    it.username.lowercase().contains(q) ||
                    it.ultimoMensaje.lowercase().contains(q)
        }
    }

    fun obtenerConversacionPorId(id: Int): Conversacion? =
        conversaciones.firstOrNull { it.id == id }

    fun obtenerMensajes(conversacionId: Int): List<Mensaje> =
        mensajesPorConversacion[conversacionId]?.toList() ?: emptyList()

    fun enviarMensaje(conversacionId: Int, texto: String): Mensaje {
        val lista = mensajesPorConversacion.getOrPut(conversacionId) { mutableListOf() }
        val nuevoId = (lista.maxOfOrNull { it.id } ?: 0) + 1
        val mensaje = Mensaje(nuevoId, texto, true, "ahora")
        lista.add(mensaje)

        // Actualizar último mensaje en la conversación
        val idx = conversaciones.indexOfFirst { it.id == conversacionId }
        if (idx >= 0) {
            conversaciones[idx] = conversaciones[idx].copy(
                ultimoMensaje = texto,
                tiempo = "ahora",
                noLeido = false
            )
        }
        return mensaje
    }
}