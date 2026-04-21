package com.banquor.ui.perfil.fragments

import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import androidx.fragment.app.Fragment
import com.banquor.R

class CambiarContrasenaFragment : Fragment(R.layout.fragment_cambiar_contrasena) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<ImageButton>(R.id.btn_atras_cambiar_contrasena).setOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }
    }
}