package com.banquor.ui.perfil.data

object ConfiguracionPrefsRepository {

    // Notificaciones
    var actividadSocial: Boolean = true
    var nuevosSeguidores: Boolean = true
    var mensajesDirectos: Boolean = true
    var nuevosRestaurantesCerca: Boolean = true
    var ofertasPromociones: Boolean = false
    var actualizacionesFavoritos: Boolean = true
    var respuestasResenas: Boolean = true
    var resenasAmigos: Boolean = false

    // Privacidad
    var cuentaPrivada: Boolean = false
    var mostrarEstadoLinea: Boolean = true
    var mostrarRestaurantesVisitados: Boolean = true
    var compartirUbicacion: Boolean = false
    var autenticacionDosFactores: Boolean = false

    // Idioma — guarda el código ISO ("es", "en", "fr", etc.)
    var codigoIdioma: String = "es"
}