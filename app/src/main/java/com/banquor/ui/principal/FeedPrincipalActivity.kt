package com.banquor.ui.principal

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.banquor.R
import com.banquor.ui.perfil.fragments.PerfilUsuarioFragment
import com.banquor.ui.principal.fragments.feed.InicioFragment
import com.banquor.ui.principal.fragments.notificaciones.NotificacionesFragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class FeedPrincipalActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_feed_principal)

        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        if (savedInstanceState == null) {
            abrirFragment(InicioFragment())
            bottomNavigation.selectedItemId = R.id.nav_inicio
        }

        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_inicio -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, InicioFragment())
                        .commit()
                    true
                }

                R.id.nav_alertas -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, NotificacionesFragment())
                        .commit()
                    true
                }

                R.id.nav_perfil -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, PerfilUsuarioFragment())
                        .commit()
                    true
                }

                else -> true
            }
        }
    }

    private fun abrirFragment(fragment: Fragment): Boolean {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
        return true
    }
}