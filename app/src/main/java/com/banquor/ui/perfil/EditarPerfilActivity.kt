package com.banquor.ui.perfil

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.banquor.R
import com.banquor.ui.perfil.fragments.EditarPerfilFragment

class EditarPerfilActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_editar_perfil)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.container_editar_perfil, EditarPerfilFragment())
                .commit()
        }
    }
}