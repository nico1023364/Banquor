package com.banquor.ui.autenticacion

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.banquor.R

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        //Listener de los botones
        findViewById<TextView>(R.id.btn_inicio).setOnClickListener {
            startActivity(Intent(this@SplashActivity, RegistroActivity::class.java))
        }
        findViewById<TextView>(R.id.tv_registrar_inicio).setOnClickListener {
            startActivity(Intent(this@SplashActivity, IniciarSesionActivity::class.java))
        }
    }
}
