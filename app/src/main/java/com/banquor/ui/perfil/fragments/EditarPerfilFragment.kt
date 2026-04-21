package com.banquor.ui.perfil.fragments

import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.perfil.adapters.CamposEditarPerfilAdapter
import com.banquor.ui.perfil.data.PerfilRepository

class EditarPerfilFragment : Fragment(R.layout.fragment_editar_perfil) {

    private lateinit var camposAdapter: CamposEditarPerfilAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val perfil = PerfilRepository.obtenerPerfil()

        view.findViewById<ImageView>(R.id.img_avatar_editar).setImageResource(perfil.avatarRes)

        camposAdapter = CamposEditarPerfilAdapter(PerfilRepository.obtenerCamposEditar())

        val recyclerCampos = view.findViewById<RecyclerView>(R.id.recycler_campos_editar_perfil)
        recyclerCampos.layoutManager = LinearLayoutManager(requireContext())
        recyclerCampos.adapter = camposAdapter
        recyclerCampos.isNestedScrollingEnabled = false

        view.findViewById<ImageButton>(R.id.btn_atras_editar).setOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }

        view.findViewById<TextView>(R.id.tv_guardar_perfil).setOnClickListener {
            guardarCambios()
        }
    }

    private fun guardarCambios() {
        val campos = camposAdapter.obtenerCampos()

        val nombre = campos.firstOrNull { it.key == "nombre" }?.value?.trim().orEmpty()
        val username = campos.firstOrNull { it.key == "username" }?.value?.trim().orEmpty()

        if (nombre.isBlank()) {
            Toast.makeText(requireContext(), "El nombre no puede estar vacío", Toast.LENGTH_SHORT).show()
            return
        }

        if (username.isBlank()) {
            Toast.makeText(requireContext(), "El nombre de usuario no puede estar vacío", Toast.LENGTH_SHORT).show()
            return
        }

        PerfilRepository.actualizarPerfil(campos)
        Toast.makeText(requireContext(), "Perfil actualizado", Toast.LENGTH_SHORT).show()
        requireActivity().finish()
    }
}