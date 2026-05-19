package com.banquor.ui.restaurantes

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.banquor.R
import com.banquor.ui.restaurantes.fragments.GaleriaFotosRestauranteFragment
import com.banquor.ui.restaurantes.fragments.MenuRestauranteFragment
import com.banquor.ui.restaurantes.fragments.ResumenRestauranteFragment
import com.banquor.ui.restaurantes.fragments.TodasLasResenasFragment

class DetalleRestauranteActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_RESTAURANTE_ID = "extra_restaurante_id"
        const val EXTRA_SECTION = "extra_section"

        const val SECTION_DETALLE = "detalle"
        const val SECTION_MENU = "menu"
        const val SECTION_GALERIA = "galeria"
        const val SECTION_RESENAS = "resenas"
    }

    private var restauranteId: Int = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle_restaurante)

        restauranteId = intent.getIntExtra(EXTRA_RESTAURANTE_ID, 1)
        val section = intent.getStringExtra(EXTRA_SECTION) ?: SECTION_DETALLE

        if (savedInstanceState == null) {
            abrirSeccion(section, restauranteId, false)
        }
    }

    fun abrirSeccion(section: String, restauranteId: Int, agregarBackStack: Boolean = true) {
        val fragment = when (section) {
            SECTION_MENU -> MenuRestauranteFragment.newInstance(restauranteId)
            SECTION_GALERIA -> GaleriaFotosRestauranteFragment.newInstance(restauranteId)
            SECTION_RESENAS -> TodasLasResenasFragment.newInstance(restauranteId)
            else -> ResumenRestauranteFragment.newInstance(restauranteId)
        }

        supportFragmentManager.beginTransaction().apply {
            replace(R.id.container_detalle_restaurante, fragment)
            if (agregarBackStack) addToBackStack(null)
            commit()
        }
    }
}