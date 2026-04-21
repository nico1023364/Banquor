package com.banquor.ui.publicaciones.fragments

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.publicaciones.adapters.ComentarioAdapter
import com.banquor.ui.publicaciones.data.PublicacionRepository
import com.banquor.ui.restaurantes.DetalleRestauranteActivity

class DetallePublicacionFragment : Fragment(R.layout.fragment_detalle_publicacion) {

    companion object {
        private const val ARG_PUBLICACION_ID = "publicacion_id"

        fun newInstance(publicacionId: Int): DetallePublicacionFragment {
            return DetallePublicacionFragment().apply {
                arguments = Bundle().apply {
                    putInt(ARG_PUBLICACION_ID, publicacionId)
                }
            }
        }
    }

    private lateinit var comentarioAdapter: ComentarioAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val publicacionId = arguments?.getInt(ARG_PUBLICACION_ID) ?: 1
        val publicacion = PublicacionRepository.obtenerPublicacion(publicacionId)

        view.findViewById<ImageButton>(R.id.btn_atras_detalle_publicacion).setOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }

        view.findViewById<ImageView>(R.id.img_publicacion_detalle).setImageResource(publicacion.imagenRes)
        view.findViewById<TextView>(R.id.tv_likes_detalle).text = publicacion.likes.toString()
        view.findViewById<TextView>(R.id.tv_comentarios_detalle).text = publicacion.comentariosCount.toString()
        view.findViewById<TextView>(R.id.tv_usuario_detalle).text = publicacion.usuario
        view.findViewById<TextView>(R.id.tv_restaurante_detalle).text = publicacion.restaurante
        view.findViewById<TextView>(R.id.tv_descripcion_detalle).text = publicacion.descripcion
        view.findViewById<TextView>(R.id.tv_titulo_comentarios).text =
            "Comentarios (${publicacion.comentariosCount})"

        // AQUÍ se conecta con el detalle del restaurante
        view.findViewById<TextView>(R.id.tv_restaurante_detalle).setOnClickListener {
            val intent = Intent(requireContext(), DetalleRestauranteActivity::class.java)
            intent.putExtra(DetalleRestauranteActivity.EXTRA_RESTAURANTE_ID, publicacion.restauranteId)
            intent.putExtra(
                DetalleRestauranteActivity.EXTRA_SECTION,
                DetalleRestauranteActivity.SECTION_DETALLE
            )
            startActivity(intent)
        }

        comentarioAdapter = ComentarioAdapter()

        val recyclerComentarios = view.findViewById<RecyclerView>(R.id.recycler_comentarios)
        recyclerComentarios.layoutManager = LinearLayoutManager(requireContext())
        recyclerComentarios.adapter = comentarioAdapter
        recyclerComentarios.isNestedScrollingEnabled = false

        comentarioAdapter.submitList(publicacion.comentarios)
    }
}