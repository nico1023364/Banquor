package com.banquor.ui.autenticacion

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.banquor.R
import com.banquor.SupabaseClient
import com.banquor.ui.principal.FeedPrincipalActivity
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.status.SessionStatus
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // Verificar si hay sesión activa de Supabase
        lifecycleScope.launch {
            try {
                val status = SupabaseClient.client.auth.sessionStatus.first {
                    it !is SessionStatus.Initializing
                }
                if (status is SessionStatus.Authenticated) {
                    // Hay sesión activa → ir directo al feed
                    startActivity(Intent(this@SplashActivity, FeedPrincipalActivity::class.java))
                    finish()
                    return@launch
                }
                // Si no hay sesión, mostramos los botones normales
            } catch (_: Exception) {
                // En caso de error, dejamos la pantalla de splash normal
            }
        }

        findViewById<TextView>(R.id.btn_inicio).setOnClickListener {
            startActivity(Intent(this@SplashActivity, RegistroActivity::class.java))
        }
        findViewById<TextView>(R.id.tv_registrar_inicio).setOnClickListener {
            startActivity(Intent(this@SplashActivity, IniciarSesionActivity::class.java))
        }
    }
}