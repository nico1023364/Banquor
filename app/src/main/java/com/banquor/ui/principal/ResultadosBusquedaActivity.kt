package com.banquor.ui.principal

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.banquor.R
import com.banquor.ui.perfil.PerfilUsuarioActivity
import com.banquor.ui.restaurantes.EscribirResenaActivity
import kotlin.jvm.java

class ResultadosBusquedaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultados_busqueda)

        // 1. Vinculamos el componente del XML
        val bottomNavigation = findViewById<com.google.android.material.bottomnavigation.BottomNavigationView>(R.id.bottom_navigation)

// 2. Configuramos la navegación
        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_inicio -> {
                    // Ya estás en el Feed, podrías hacer un scroll hacia arriba o refrescar
                    true
                }
                R.id.nav_explorar -> {
                    // Abre la pantalla de búsqueda
                    val intent = Intent(this, BusquedaActivity::class.java)
                    startActivity(intent)
                    true
                }
                R.id.nav_add -> {
                    // Abre la pantalla para escribir una reseña
                    val intent = Intent(this, EscribirResenaActivity::class.java)
                    startActivity(intent)
                    true
                }
                R.id.nav_alertas -> {

                    true
                }
                R.id.nav_perfil -> {
                    // Abre la pantalla del perfil de usuario
                    val intent = Intent(this, PerfilUsuarioActivity::class.java)
                    startActivity(intent)
                    true
                }
                else -> false
            }
        }
    }
}
