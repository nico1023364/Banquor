package com.banquor.ui.mensajes.model

import com.banquor.R

data class Conversacion(
    val id: Int,
    val nombreUsuario: String,
    val username: String,
    val ultimoMensaje: String,
    val tiempo: String,
    val noLeido: Boolean = false,
    val avatarRes: Int = R.drawable.user_profile_placeholder
)