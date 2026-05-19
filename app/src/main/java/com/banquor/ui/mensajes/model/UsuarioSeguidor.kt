package com.banquor.ui.mensajes.model

import com.banquor.R

data class UsuarioSeguidor(
    val id: Int,
    val nombre: String,
    val username: String,
    val siguiendo: Boolean,
    val avatarRes: Int = R.drawable.user_profile_placeholder
)