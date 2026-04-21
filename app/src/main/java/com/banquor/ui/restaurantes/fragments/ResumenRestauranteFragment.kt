package com.banquor.ui.restaurantes.fragments

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.banquor.R
import com.banquor.ui.restaurantes.DetalleRestauranteActivity
import com.banquor.ui.restaurantes.data.RestauranteRepository

class ResumenRestauranteFragment : Fragment(R.layout.fragment_resumen_restaurante) {

    companion object {
        private const val ARG_RESTAURANTE_ID = "restaurante_id"

        fun newInstance(restauranteId: Int): ResumenRestauranteFragment {
            val fragment = ResumenRestauranteFragment()
            fragment.arguments = Bundle().apply {
                putInt(ARG_RESTAURANTE_ID, restauranteId)
            }
            return fragment
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val restauranteId = arguments?.getInt(ARG_RESTAURANTE_ID) ?: 1
        val restaurante = RestauranteRepository.obtenerRestaurante(restauranteId)

        view.findViewById<TextView>(R.id.tv_nombre_restaurante_resumen).text = restaurante.nombre
        view.findViewById<TextView>(R.id.tv_subtitulo_restaurante_resumen).text = restaurante.subtitulo

        view.findViewById<Button>(R.id.btn_ir_menu).setOnClickListener {
            (activity as? DetalleRestauranteActivity)?.abrirSeccion(
                DetalleRestauranteActivity.SECTION_MENU,
                restauranteId
            )
        }

        view.findViewById<Button>(R.id.btn_ir_fotos).setOnClickListener {
            (activity as? DetalleRestauranteActivity)?.abrirSeccion(
                DetalleRestauranteActivity.SECTION_GALERIA,
                restauranteId
            )
        }
    }
}