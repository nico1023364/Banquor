package com.banquor.ui.perfil.fragments

import android.content.Intent
import android.os.Bundle
import android.view.MotionEvent
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.perfil.ConfiguracionActivity
import com.banquor.ui.perfil.EditarPerfilActivity
import com.banquor.ui.perfil.adapters.EstadisticaPerfilAdapter
import com.banquor.ui.perfil.adapters.PublicacionPerfilAdapter
import com.banquor.ui.perfil.data.PerfilManager
import com.banquor.ui.perfil.data.PerfilRepository

class PerfilUsuarioFragment : Fragment(R.layout.fragment_perfil_usuario) {

    private lateinit var estadisticasAdapter: EstadisticaPerfilAdapter
    private lateinit var publicacionesAdapter: PublicacionPerfilAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        estadisticasAdapter = EstadisticaPerfilAdapter { position, _ ->
            when (position) {
                1 -> {
                    val intent = Intent(requireContext(), com.banquor.ui.mensajes.SeguidoresActivity::class.java)
                    intent.putExtra("en_seguidores", true)
                    startActivity(intent)
                }
                2 -> {
                    val intent = Intent(requireContext(), com.banquor.ui.mensajes.SeguidoresActivity::class.java)
                    intent.putExtra("en_seguidores", false)
                    startActivity(intent)
                }
            }
        }
        publicacionesAdapter = PublicacionPerfilAdapter()

        val recyclerEstadisticas = view.findViewById<RecyclerView>(R.id.recycler_estadisticas_perfil)
        recyclerEstadisticas.layoutManager = GridLayoutManager(requireContext(), 3)
        recyclerEstadisticas.adapter = estadisticasAdapter

        val recyclerPublicaciones = view.findViewById<RecyclerView>(R.id.recycler_publicaciones_perfil)
        recyclerPublicaciones.layoutManager = GridLayoutManager(requireContext(), 3)
        recyclerPublicaciones.adapter = publicacionesAdapter
        recyclerPublicaciones.isNestedScrollingEnabled = false

        view.findViewById<TextView>(R.id.btn_editar_perfil).setOnClickListener {
            startActivity(Intent(requireContext(), EditarPerfilActivity::class.java))
        }

        view.findViewById<ImageView>(R.id.img_settings_perfil).setOnClickListener {
            startActivity(Intent(requireContext(), ConfiguracionActivity::class.java))
        }

        view.findViewById<View>(R.id.tab_guardados_perfil).setOnClickListener {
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
        val perfilMock = PerfilRepository.obtenerPerfil()

        // Datos reales del usuario logueado
        val nombreReal = PerfilManager.obtenerNombre()
        val bioReal = PerfilManager.obtenerBio()

        view.findViewById<TextView>(R.id.tv_nombre_perfil).text = nombreReal
        view.findViewById<TextView>(R.id.tv_bio_perfil).text =
            bioReal.ifBlank { "Aún no has agregado una biografía" }

        // Avatar: si hay foto local guardada la usamos, sino el placeholder
        val imgAvatar = view.findViewById<ImageView>(R.id.img_avatar_perfil)
        val avatarUri = PerfilManager.obtenerAvatarUri(requireContext())
        if (avatarUri != null) {
            try {
                imgAvatar.setImageURI(avatarUri)
            } catch (_: Exception) {
                imgAvatar.setImageResource(perfilMock.avatarRes)
            }
        } else {
            imgAvatar.setImageResource(perfilMock.avatarRes)
        }

        // Estadísticas y publicaciones siguen del mock por ahora
        estadisticasAdapter.submitList(perfilMock.estadisticas)
        publicacionesAdapter.submitList(perfilMock.publicaciones)
    }
}