package com.banquor.ui.perfil

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.banquor.R
import com.banquor.ui.perfil.data.ConfiguracionPrefsRepository
import com.banquor.ui.perfil.data.PerfilRepository
import io.github.jan.supabase.auth.auth
import kotlinx.coroutines.launch
import androidx.lifecycle.lifecycleScope

class ConfiguracionActivity : AppCompatActivity() {

    private val nombresIdioma = mapOf(
        "es" to "Español", "en" to "English", "fr" to "Français",
        "de" to "Deutsch", "it" to "Italiano", "pt" to "Português",
        "ja" to "日本語", "zh" to "中文"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_configuracion)

        findViewById<ImageButton>(R.id.btn_atras_config).setOnClickListener { finish() }

        cargarPerfil()

        findViewById<LinearLayout>(R.id.row_editar_perfil).setOnClickListener {
            startActivity(Intent(this, EditarPerfilActivity::class.java))
        }
        findViewById<LinearLayout>(R.id.row_cambiar_contrasena).setOnClickListener {
            startActivity(Intent(this, CambiarContrasenaActivity::class.java))
        }
        findViewById<LinearLayout>(R.id.row_idioma).setOnClickListener {
            startActivity(Intent(this, IdiomaActivity::class.java))
        }
        findViewById<LinearLayout>(R.id.row_notificaciones).setOnClickListener {
            startActivity(Intent(this, NotificacionesAjustesActivity::class.java))
        }
        findViewById<LinearLayout>(R.id.row_privacidad).setOnClickListener {
            startActivity(Intent(this, PrivacidadSeguridadActivity::class.java))
        }
        findViewById<LinearLayout>(R.id.row_centro_ayuda).setOnClickListener {
            startActivity(Intent(this, CentroAyudaActivity::class.java))
        }

        // Botón Cerrar Sesión
        findViewById<TextView>(R.id.btn_cerrar_sesion).setOnClickListener {
            mostrarDialogoCerrarSesion()
        }
    }

    override fun onResume() {
        super.onResume()
        cargarPerfil()
        // Actualizar el valor mostrado del idioma cuando se vuelve de IdiomaActivity
        findViewById<TextView>(R.id.tv_idioma_valor).text =
            nombresIdioma[ConfiguracionPrefsRepository.codigoIdioma] ?: "Español"
    }

    private fun cargarPerfil() {
        val perfilMock = PerfilRepository.obtenerPerfil()

        // Avatar: foto local si existe, sino placeholder
        val imgAvatar = findViewById<ImageView>(R.id.img_avatar_config)
        val avatarUri = com.banquor.ui.perfil.data.PerfilManager.obtenerAvatarUri(this)
        if (avatarUri != null) {
            try { imgAvatar.setImageURI(avatarUri) }
            catch (_: Exception) { imgAvatar.setImageResource(perfilMock.avatarRes) }
        } else {
            imgAvatar.setImageResource(perfilMock.avatarRes)
        }

        // Nombre y email reales
        findViewById<TextView>(R.id.tv_nombre_config).text =
            com.banquor.ui.perfil.data.PerfilManager.obtenerNombre()
        findViewById<TextView>(R.id.tv_email_config).text =
            com.banquor.ui.perfil.data.PerfilManager.obtenerEmail()
                .ifBlank { "Sin sesión activa" }
    }

    private fun mostrarDialogoCerrarSesion() {
        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle(getString(R.string.cerrar_sesion))
            .setMessage(getString(R.string.cerrar_sesion_pregunta))
            .setPositiveButton(getString(R.string.cerrar_sesion)) { _, _ ->
                cerrarSesion()
            }
            .setNegativeButton(getString(R.string.cancelar), null)
            .show()
    }

    private fun cerrarSesion() {
        lifecycleScope.launch {
            try {
                com.banquor.SupabaseClient.client.auth.signOut()
                com.banquor.data.CredencialesManager.limpiarCredenciales(this@ConfiguracionActivity)
                com.banquor.ui.perfil.data.PerfilManager.limpiarAvatar(this@ConfiguracionActivity)  // ← AÑADE ESTA LÍNEA

                val intent = Intent(this@ConfiguracionActivity,
                    com.banquor.ui.autenticacion.SplashActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
                finishAffinity()
            } catch (e: Exception) {
                android.widget.Toast.makeText(
                    this@ConfiguracionActivity,
                    "Error al cerrar sesión: ${e.message}",
                    android.widget.Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}