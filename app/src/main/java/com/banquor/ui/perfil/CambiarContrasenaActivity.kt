package com.banquor.ui.perfil

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.banquor.R
import com.banquor.ui.perfil.fragments.CambiarContrasenaFragment

class CambiarContrasenaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cambiar_contrasena)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.container_cambiar_contrasena, CambiarContrasenaFragment())
                .commit()
        }
    }
}