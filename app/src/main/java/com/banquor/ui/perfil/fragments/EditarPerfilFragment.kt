package com.banquor.ui.perfil.fragments

import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.perfil.adapters.CamposEditarPerfilAdapter
import com.banquor.ui.perfil.data.PerfilManager
import com.banquor.ui.perfil.model.CampoEditablePerfil
import kotlinx.coroutines.launch

class EditarPerfilFragment : Fragment(R.layout.fragment_editar_perfil) {

    private lateinit var camposAdapter: CamposEditarPerfilAdapter
    private var avatarUriNuevo: Uri? = null

    private val pickPhotoLauncher = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            try {
                requireContext().contentResolver.takePersistableUriPermission(
                    it,
                    android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
            } catch (_: SecurityException) { }
            avatarUriNuevo = it
            view?.findViewById<ImageView>(R.id.img_avatar_editar)?.setImageURI(it)
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Foto actual
        val imgAvatar = view.findViewById<ImageView>(R.id.img_avatar_editar)
        val avatarUriActual = PerfilManager.obtenerAvatarUri(requireContext())
        if (avatarUriActual != null) {
            try { imgAvatar.setImageURI(avatarUriActual) }
            catch (_: Exception) { imgAvatar.setImageResource(R.drawable.user_profile_placeholder) }
        } else {
            imgAvatar.setImageResource(R.drawable.user_profile_placeholder)
        }

        // Toca el avatar → escoger foto
        imgAvatar.isClickable = true
        imgAvatar.setOnClickListener {
            pickPhotoLauncher.launch("image/*")
        }

        // Construir campos a editar usando los datos reales de Supabase
        val campos = mutableListOf(
            CampoEditablePerfil("nombre", "Nombre", PerfilManager.obtenerNombre()),
            CampoEditablePerfil("username", "Nombre de usuario", PerfilManager.obtenerUsername()),
            CampoEditablePerfil("bio", "Bio", PerfilManager.obtenerBio(), multilinea = true),
            CampoEditablePerfil("sitioWeb", "Sitio web", PerfilManager.obtenerSitioWeb(), hint = "https://"),
            CampoEditablePerfil("ubicacion", "Ubicación", PerfilManager.obtenerUbicacion())
        )

        camposAdapter = CamposEditarPerfilAdapter(campos)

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
        val mapa = campos.associate { it.key to it.value.trim() }

        val nombre = mapa["nombre"].orEmpty()
        val username = mapa["username"].orEmpty()
        val bio = mapa["bio"].orEmpty()
        val ubicacion = mapa["ubicacion"].orEmpty()
        val sitioWeb = mapa["sitioWeb"].orEmpty()

        if (nombre.isBlank()) {
            Toast.makeText(requireContext(), "El nombre no puede estar vacío", Toast.LENGTH_SHORT).show()
            return
        }
        if (username.isBlank()) {
            Toast.makeText(requireContext(), "El nombre de usuario no puede estar vacío", Toast.LENGTH_SHORT).show()
            return
        }

        // Guardar foto local primero (no requiere red)
        avatarUriNuevo?.let { PerfilManager.guardarAvatarUri(requireContext(), it) }

        // Guardar en Supabase
        lifecycleScope.launch {
            try {
                PerfilManager.actualizarPerfil(
                    nombre = nombre,
                    username = username,
                    bio = bio,
                    ubicacion = ubicacion,
                    sitioWeb = sitioWeb
                )
                Toast.makeText(requireContext(), "Perfil actualizado", Toast.LENGTH_SHORT).show()
                requireActivity().finish()
            } catch (e: Exception) {
                Toast.makeText(
                    requireContext(),
                    "Error al guardar: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }
}