package com.banquor.ui.perfil.fragments

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.banquor.R
import com.google.android.material.button.MaterialButton

class CambiarContrasenaFragment : Fragment(R.layout.fragment_cambiar_contrasena) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<ImageButton>(R.id.btn_atras_cambiar_contrasena).setOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }

        val etNueva = view.findViewById<EditText>(R.id.et_nueva_contrasena)
        val etConfirmar = view.findViewById<EditText>(R.id.et_confirmar_nueva_contrasena)
        val etActual = view.findViewById<EditText>(R.id.et_contrasena_actual)

        etNueva.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                actualizarRequisitos(view, s?.toString().orEmpty())
            }
            override fun beforeTextChanged(s: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(s: CharSequence?, p1: Int, p2: Int, p3: Int) {}
        })

        // Inicializar los íconos en rojo/X
        actualizarRequisitos(view, "")

        view.findViewById<MaterialButton>(R.id.btn_actualizar_contrasena).setOnClickListener {
            val actual = etActual.text.toString()
            val nueva = etNueva.text.toString()
            val confirmar = etConfirmar.text.toString()

            if (actual.isBlank()) {
                Toast.makeText(requireContext(), "Ingresa tu contraseña actual", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (!cumpleTodosLosRequisitos(nueva)) {
                Toast.makeText(requireContext(), "La nueva contraseña no cumple los requisitos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (nueva != confirmar) {
                Toast.makeText(requireContext(), "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            Toast.makeText(requireContext(), "¡Contraseña actualizada!", Toast.LENGTH_SHORT).show()
            requireActivity().finish()
        }
    }

    private fun cumpleTodosLosRequisitos(pass: String): Boolean {
        return pass.length >= 8 &&
                pass.any { it.isUpperCase() } &&
                pass.any { it.isDigit() } &&
                pass.any { !it.isLetterOrDigit() }
    }

    private fun actualizarRequisitos(view: View, pass: String) {
        actualizarFila(
            view,
            cumple = pass.length >= 8,
            iconId = R.id.icon_req_longitud,
            textId = R.id.tv_req_longitud
        )
        actualizarFila(
            view,
            cumple = pass.any { it.isUpperCase() },
            iconId = R.id.icon_req_mayuscula,
            textId = R.id.tv_req_mayuscula
        )
        actualizarFila(
            view,
            cumple = pass.any { it.isDigit() },
            iconId = R.id.icon_req_numero,
            textId = R.id.tv_req_numero
        )
        actualizarFila(
            view,
            cumple = pass.any { !it.isLetterOrDigit() },
            iconId = R.id.icon_req_especial,
            textId = R.id.tv_req_especial
        )
    }

    private fun actualizarFila(view: View, cumple: Boolean, iconId: Int, textId: Int) {
        val ctx = requireContext()
        val icon = view.findViewById<ImageView>(iconId)
        val texto = view.findViewById<TextView>(textId)
        if (cumple) {
            icon.setImageResource(R.drawable.ic_check_circle_green)
            texto.setTextColor(ContextCompat.getColor(ctx, R.color.holo_green))
        } else {
            icon.setImageResource(R.drawable.ic_close_circle_dark)
            texto.setTextColor(ContextCompat.getColor(ctx, R.color.text))
        }
    }
}