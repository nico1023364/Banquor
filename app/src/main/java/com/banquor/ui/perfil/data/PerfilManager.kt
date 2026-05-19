package com.banquor.ui.perfil.data

import android.content.Context
import android.net.Uri
import com.banquor.SupabaseClient
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.user.UserInfo
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.jsonPrimitive

/**
 * Gestiona los datos del perfil del usuario actual.
 * - Nombre, bio, username, ubicación, sitio web → user_metadata en Supabase
 * - Foto de perfil → URI guardada localmente en SharedPreferences
 */
object PerfilManager {

    private const val PREFS = "perfil_local"
    private const val KEY_AVATAR_URI = "avatar_uri"

    // ---------- LECTURA ----------

    fun obtenerUsuario(): UserInfo? = SupabaseClient.client.auth.currentUserOrNull()

    fun obtenerNombre(): String {
        val user = obtenerUsuario() ?: return "Usuario"
        val nombreMeta = user.userMetadata?.get("nombre")?.jsonPrimitive?.contentOrNull
        return nombreMeta?.takeIf { it.isNotBlank() }
            ?: user.email?.substringBefore("@")?.replaceFirstChar { it.uppercase() }
            ?: "Usuario"
    }

    fun obtenerUsername(): String {
        val user = obtenerUsuario() ?: return "@usuario"
        val usernameMeta = user.userMetadata?.get("username")?.jsonPrimitive?.contentOrNull
        return usernameMeta?.takeIf { it.isNotBlank() }
            ?: "@${user.email?.substringBefore("@") ?: "usuario"}"
    }

    fun obtenerBio(): String {
        val user = obtenerUsuario() ?: return ""
        return user.userMetadata?.get("bio")?.jsonPrimitive?.contentOrNull.orEmpty()
    }

    fun obtenerUbicacion(): String {
        val user = obtenerUsuario() ?: return ""
        return user.userMetadata?.get("ubicacion")?.jsonPrimitive?.contentOrNull.orEmpty()
    }

    fun obtenerSitioWeb(): String {
        val user = obtenerUsuario() ?: return ""
        return user.userMetadata?.get("sitioWeb")?.jsonPrimitive?.contentOrNull.orEmpty()
    }

    fun obtenerEmail(): String = obtenerUsuario()?.email.orEmpty()

    fun obtenerAvatarUri(context: Context): Uri? {
        val s = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getString(KEY_AVATAR_URI, null)
        return s?.let { runCatching { Uri.parse(it) }.getOrNull() }
    }

    // ---------- ESCRITURA ----------

    /**
     * Actualiza los datos del perfil en user_metadata de Supabase.
     * Es una suspend fun: debe llamarse desde un CoroutineScope.
     */
    suspend fun actualizarPerfil(
        nombre: String,
        username: String,
        bio: String,
        ubicacion: String,
        sitioWeb: String
    ) {
        SupabaseClient.client.auth.updateUser {
            data = buildJsonObject {
                put("nombre", JsonPrimitive(nombre))
                put("username", JsonPrimitive(username))
                put("bio", JsonPrimitive(bio))
                put("ubicacion", JsonPrimitive(ubicacion))
                put("sitioWeb", JsonPrimitive(sitioWeb))
            }
        }
    }

    fun guardarAvatarUri(context: Context, uri: Uri) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_AVATAR_URI, uri.toString())
            .apply()
    }

    fun limpiarAvatar(context: Context) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .remove(KEY_AVATAR_URI)
            .apply()
    }
}