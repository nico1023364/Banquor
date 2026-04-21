package com.banquor.ui.autenticacion

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.biometric.BiometricManager
import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import androidx.lifecycle.lifecycleScope
import com.banquor.R
import com.banquor.SupabaseClient
import com.banquor.data.CredencialesManager
import com.banquor.ui.principal.FeedPrincipalActivity
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.Google
import io.github.jan.supabase.auth.providers.builtin.Email
import io.github.jan.supabase.auth.providers.builtin.IDToken
import kotlinx.coroutines.launch

class IniciarSesionActivity : AppCompatActivity() {

    private var tvIngresarConHuella: TextView? = null
    private lateinit var etCorreo: EditText
    private lateinit var etContrasena: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_iniciar_sesion)

        etCorreo = findViewById(R.id.in_correo)
        etContrasena = findViewById(R.id.in_contrasena)

        tvIngresarConHuella = findViewById(R.id.login_huella)

        configurarVisibilidadHuella()

        findViewById<TextView>(R.id.in_tv_registrate).setOnClickListener {
            startActivity(Intent(this, RegistroActivity::class.java))
        }

        findViewById<TextView>(R.id.in_recuperar_contrasena).setOnClickListener {
            Toast.makeText(this, "Próximamente", Toast.LENGTH_SHORT).show()
        }

        findViewById<com.google.android.material.button.MaterialButton>(R.id.btn_inicio)
            .setOnClickListener {
                iniciarSesion()
            }

        findViewById<LinearLayout>(R.id.btn_google).setOnClickListener {
            iniciarSesionConGoogle()
        }

        tvIngresarConHuella?.setOnClickListener {
            mostrarDialogHuella()
        }
    }

    override fun onResume() {
        super.onResume()
        configurarVisibilidadHuella()
    }

    private fun configurarVisibilidadHuella() {
        val huellaActiva = CredencialesManager.huellaActiva(this)

        val biometricManager = BiometricManager.from(this)
        val huellaDisponible =
            biometricManager.canAuthenticate(
                BiometricManager.Authenticators.BIOMETRIC_STRONG
            ) == BiometricManager.BIOMETRIC_SUCCESS

        tvIngresarConHuella?.visibility =
            if (huellaActiva && huellaDisponible) View.VISIBLE else View.GONE
    }

    private fun iniciarSesion() {
        val correo = etCorreo.text.toString().trim()
        val contrasena = etContrasena.text.toString()

        if (correo.isEmpty() || contrasena.isEmpty()) {
            Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show()
            return
        }

        lifecycleScope.launch {
            try {
                SupabaseClient.client.auth.signInWith(Email) {
                    email = correo
                    password = contrasena
                }

                CredencialesManager.guardarCredenciales(
                    context = this@IniciarSesionActivity,
                    correo = correo,
                    contrasena = contrasena,
                    huellaActiva = true
                )

                irAlFeed()
            } catch (e: Exception) {
                val mensaje = when {
                    e.message?.contains("Invalid login credentials", ignoreCase = true) == true ->
                        "Correo o contraseña incorrectos"
                    else -> "Error al iniciar sesión: ${e.message}"
                }
                Toast.makeText(this@IniciarSesionActivity, mensaje, Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun iniciarSesionConGoogle() {
        lifecycleScope.launch {
            try {
                val googleIdOption = GetGoogleIdOption.Builder()
                    .setFilterByAuthorizedAccounts(false)
                    .setServerClientId("602344744135-vjvt4habmrhai4fe9gia04q15vteft3a.apps.googleusercontent.com")
                    .setAutoSelectEnabled(false)
                    .build()

                val request = GetCredentialRequest.Builder()
                    .addCredentialOption(googleIdOption)
                    .build()

                val credentialManager = CredentialManager.create(this@IniciarSesionActivity)
                val result = credentialManager.getCredential(
                    context = this@IniciarSesionActivity,
                    request = request
                )

                val googleIdTokenCredential =
                    GoogleIdTokenCredential.createFrom(result.credential.data)

                SupabaseClient.client.auth.signInWith(IDToken) {
                    idToken = googleIdTokenCredential.idToken
                    provider = Google
                }

                irAlFeed()
            } catch (e: Exception) {
                Toast.makeText(
                    this@IniciarSesionActivity,
                    "Error con Google: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    private fun mostrarDialogHuella() {
        val correo = CredencialesManager.obtenerCorreo(this)
        val contrasena = CredencialesManager.obtenerContrasena(this)

        if (correo.isNullOrBlank() || contrasena.isNullOrBlank()) {
            Toast.makeText(this, "Primero inicia sesión con email", Toast.LENGTH_SHORT).show()
            return
        }

        val executor = ContextCompat.getMainExecutor(this)
        val biometricPrompt = BiometricPrompt(
            this,
            executor,
            object : BiometricPrompt.AuthenticationCallback() {
                override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                    lifecycleScope.launch {
                        try {
                            SupabaseClient.client.auth.signInWith(Email) {
                                email = correo
                                password = contrasena
                            }
                            irAlFeed()
                        } catch (e: Exception) {
                            Toast.makeText(
                                this@IniciarSesionActivity,
                                "Error al iniciar con huella: ${e.message}",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }
                }

                override fun onAuthenticationFailed() {
                    Toast.makeText(
                        this@IniciarSesionActivity,
                        "Autenticación fallida",
                        Toast.LENGTH_SHORT
                    ).show()
                }

                override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                    Toast.makeText(
                        this@IniciarSesionActivity,
                        "Error biométrico: $errString",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        )

        val promptInfo = BiometricPrompt.PromptInfo.Builder()
            .setTitle("Acceso con huella")
            .setSubtitle("Usa tu huella para ingresar")
            .setNegativeButtonText("Cancelar")
            .build()

        biometricPrompt.authenticate(promptInfo)
    }

    private fun irAlFeed() {
        startActivity(Intent(this, FeedPrincipalActivity::class.java))
        finishAffinity()
    }
}