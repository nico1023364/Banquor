package com.banquor.ui.autenticacion

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.banquor.R
import com.banquor.SupabaseClient
import com.banquor.ui.principal.FeedPrincipalActivity
import com.google.android.material.button.MaterialButton
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import kotlinx.coroutines.launch

class RegistroActivity : AppCompatActivity() {

    private lateinit var etNombre: EditText
    private lateinit var etCorreo: EditText
    private lateinit var etContrasena: EditText
    private lateinit var etConfirmarContrasena: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)

        etNombre = findViewById(R.id.in_nombre_register)
        etCorreo = findViewById(R.id.in_correo_register)
        etContrasena = findViewById(R.id.in_contrasena_register)
        etConfirmarContrasena = findViewById(R.id.in_recontrasena_register)

        findViewById<ImageButton>(R.id.btn_atras).setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        findViewById<MaterialButton>(R.id.btn_inicio).setOnClickListener {
            registrarUsuario()
        }

        findViewById<TextView>(R.id.in_tv_iniciarsesion).setOnClickListener {
            startActivity(Intent(this, IniciarSesionActivity::class.java))
            finish()
        }
    }

    private fun registrarUsuario() {
        val nombre = etNombre.text.toString().trim()
        val correo = etCorreo.text.toString().trim().lowercase()
        val contrasena = etContrasena.text.toString()
        val confirmar = etConfirmarContrasena.text.toString()

        if (nombre.isEmpty() || correo.isEmpty() || contrasena.isEmpty() || confirmar.isEmpty()) {
            Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show()
            return
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            Toast.makeText(this, "Ingresa un correo válido", Toast.LENGTH_SHORT).show()
            return
        }

        if (contrasena.length < 8) {
            Toast.makeText(this, "La contraseña debe tener mínimo 8 caracteres", Toast.LENGTH_SHORT).show()
            return
        }

        if (contrasena != confirmar) {
            Toast.makeText(this, "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show()
            return
        }

        lifecycleScope.launch {
            try {
                SupabaseClient.client.auth.signUpWith(Email) {
                    email = correo
                    password = contrasena
                    data = kotlinx.serialization.json.buildJsonObject {
                        put("nombre", kotlinx.serialization.json.JsonPrimitive(nombre))
                        put("username", kotlinx.serialization.json.JsonPrimitive(
                            "@" + correo.substringBefore("@")
                        ))
                        put("bio", kotlinx.serialization.json.JsonPrimitive(""))
                        put("ubicacion", kotlinx.serialization.json.JsonPrimitive(""))
                        put("sitioWeb", kotlinx.serialization.json.JsonPrimitive(""))
                    }
                }

                Toast.makeText(
                    this@RegistroActivity,
                    "Registro exitoso. Ahora inicia sesión.",
                    Toast.LENGTH_LONG
                ).show()

                startActivity(Intent(this@RegistroActivity, IniciarSesionActivity::class.java))
                finish()
            } catch (e: Exception) {
                val detalle = """
                Tipo: ${e::class.java.simpleName}
                Mensaje: ${e.message ?: "Sin mensaje"}
                Causa: ${e.cause?.message ?: "Sin causa"}
                Correo enviado: [$correo]
                Longitud: ${correo.length}
            """.trimIndent()

                android.util.Log.e("RegistroActivity", "Error al registrarte", e)

                androidx.appcompat.app.AlertDialog.Builder(this@RegistroActivity)
                    .setTitle("Error de registro")
                    .setMessage(detalle)
                    .setPositiveButton("OK", null)
                    .show()
            }
        }
    }
}