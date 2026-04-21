package com.banquor.ui.publicaciones

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.banquor.R
import com.banquor.ui.publicaciones.fragments.DetallePublicacionFragment

class DetallePublicacionActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_PUBLICACION_ID = "extra_publicacion_id"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle_publicacion)

        val publicacionId = intent.getIntExtra(EXTRA_PUBLICACION_ID, 1)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(
                    R.id.container_detalle_publicacion,
                    DetallePublicacionFragment.newInstance(publicacionId)
                )
                .commit()
        }
    }
}