package com.banquor.ui.perfil.fragments

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.perfil.CambiarContrasenaActivity
import com.banquor.ui.perfil.EditarPerfilActivity
import com.banquor.ui.perfil.adapters.EstadisticaPerfilAdapter
import com.banquor.ui.perfil.adapters.PublicacionPerfilAdapter
import com.banquor.ui.perfil.data.PerfilRepository

class PerfilUsuarioFragment : Fragment(R.layout.fragment_perfil_usuario) {

    private lateinit var estadisticasAdapter: EstadisticaPerfilAdapter
    private lateinit var publicacionesAdapter: PublicacionPerfilAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        estadisticasAdapter = EstadisticaPerfilAdapter()
        publicacionesAdapter = PublicacionPerfilAdapter()

        val recyclerEstadisticas = view.findViewById<RecyclerView>(R.id.recycler_estadisticas_perfil)
        recyclerEstadisticas.layoutManager = GridLayoutManager(requireContext(), 3)
        recyclerEstadisticas.adapter = estadisticasAdapter

        val recyclerPublicaciones = view.findViewById<RecyclerView>(R.id.recycler_publicaciones_perfil)
        recyclerPublicaciones.layoutManager = GridLayoutManager(requireContext(), 3)
        recyclerPublicaciones.adapter = publicacionesAdapter
        recyclerPublicaciones.isNestedScrollingEnabled = false

        val btnEditarPerfil = view.findViewById<TextView>(R.id.btn_editar_perfil)
        btnEditarPerfil.setOnClickListener {
            startActivity(Intent(requireContext(), EditarPerfilActivity::class.java))
        }

        val imgSettings = view.findViewById<ImageView>(R.id.img_settings_perfil)
        imgSettings.setOnClickListener {
            startActivity(Intent(requireContext(), CambiarContrasenaActivity::class.java))
        }

        val tabGuardados = view.findViewById<View>(R.id.tab_guardados_perfil)
        tabGuardados.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, GuardadosFragment())
                .addToBackStack(null)
                .commit()
        }

        cargarPerfil(view)
    }

    override fun onResume() {
        super.onResume()
        view?.let { cargarPerfil(it) }
    }

    private fun cargarPerfil(view: View) {
        val perfil = PerfilRepository.obtenerPerfil()

        view.findViewById<ImageView>(R.id.img_avatar_perfil).setImageResource(perfil.avatarRes)
        view.findViewById<TextView>(R.id.tv_nombre_perfil).text = perfil.nombre
        view.findViewById<TextView>(R.id.tv_bio_perfil).text = perfil.bio

        estadisticasAdapter.submitList(perfil.estadisticas)
        publicacionesAdapter.submitList(perfil.publicaciones)
    }
}