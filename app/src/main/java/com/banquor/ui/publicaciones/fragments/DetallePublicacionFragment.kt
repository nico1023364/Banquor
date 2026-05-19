package com.banquor.ui.publicaciones.fragments

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.publicaciones.adapters.ComentarioAdapter
import com.banquor.ui.publicaciones.data.PublicacionRepository
import com.banquor.ui.restaurantes.DetalleRestauranteActivity
import com.banquor.ui.social.ReportarContenidoActivity

class DetallePublicacionFragment : Fragment(R.layout.fragment_detalle_publicacion) {

    companion object {
        private const val ARG_PUBLICACION_ID = "publicacion_id"

        fun newInstance(publicacionId: Int): DetallePublicacionFragment {
            return DetallePublicacionFragment().apply {
                arguments = Bundle().apply { putInt(ARG_PUBLICACION_ID, publicacionId) }
            }
        }
    }

    private lateinit var comentarioAdapter: ComentarioAdapter
    private var publicacionId: Int = 1
    private var likeMarcado = false
    private var likesBase = 0

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        publicacionId = arguments?.getInt(ARG_PUBLICACION_ID) ?: 1
        renderPublicacion(view)

        view.findViewById<ImageButton>(R.id.btn_atras_detalle_publicacion).setOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }

        // Botón more → abre Reportar Contenido
        view.findViewById<ImageButton>(R.id.btn_more_publicacion).setOnClickListener {
            val intent = Intent(requireContext(), ReportarContenidoActivity::class.java).apply {
                putExtra(ReportarContenidoActivity.EXTRA_TIPO, "publicacion")
                putExtra(ReportarContenidoActivity.EXTRA_REFERENCIA_ID, publicacionId)
            }
            startActivity(intent)
        }

        // Restaurante → abre detalle restaurante
        view.findViewById<TextView>(R.id.tv_restaurante_detalle).setOnClickListener {
            val publicacion = PublicacionRepository.obtenerPublicacion(publicacionId)
            val intent = Intent(requireContext(), DetalleRestauranteActivity::class.java).apply {
                putExtra(DetalleRestauranteActivity.EXTRA_RESTAURANTE_ID, publicacion.restauranteId)
                putExtra(DetalleRestauranteActivity.EXTRA_SECTION, DetalleRestauranteActivity.SECTION_DETALLE)
            }
            startActivity(intent)
        }

        // Like de la publicación
        val btnLike = view.findViewById<ImageView>(R.id.btn_like_publicacion)
        val tvLikes = view.findViewById<TextView>(R.id.tv_likes_detalle)
        btnLike.setOnClickListener {
            likeMarcado = !likeMarcado
            btnLike.setImageResource(
                if (likeMarcado) R.drawable.ic_heart_filled else R.drawable.ic_heart_outline_small
            )
            tvLikes.text = (if (likeMarcado) likesBase + 1 else likesBase).toString()
        }

        // RecyclerView de comentarios
        comentarioAdapter = ComentarioAdapter(onResponder = { comentario ->
            val et = view.findViewById<EditText>(R.id.et_nuevo_comentario)
            et.setText("@${comentario.usuario.split(" ").first()} ")
            et.setSelection(et.text.length)
            et.requestFocus()
        })

        val recyclerComentarios = view.findViewById<RecyclerView>(R.id.recycler_comentarios)
        recyclerComentarios.layoutManager = LinearLayoutManager(requireContext())
        recyclerComentarios.adapter = comentarioAdapter
        recyclerComentarios.isNestedScrollingEnabled = false

        // Publicar comentario
        view.findViewById<TextView>(R.id.btn_publicar_comentario).setOnClickListener {
            val et = view.findViewById<EditText>(R.id.et_nuevo_comentario)
            val texto = et.text.toString().trim()
            if (texto.isBlank()) {
                Toast.makeText(requireContext(), "Escribe algo primero", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            PublicacionRepository.agregarComentario(publicacionId, texto)
            et.setText("")
            renderPublicacion(view)
            recyclerComentarios.scrollToPosition(0)
            Toast.makeText(requireContext(), "Comentario publicado", Toast.LENGTH_SHORT).show()
        }
    }

    private fun renderPublicacion(view: View) {
        val publicacion = PublicacionRepository.obtenerPublicacion(publicacionId)
        likesBase = publicacion.likes
        view.findViewById<ImageView>(R.id.img_publicacion_detalle).setImageResource(publicacion.imagenRes)
        view.findViewById<TextView>(R.id.tv_likes_detalle).text =
            (if (likeMarcado) likesBase + 1 else likesBase).toString()
        view.findViewById<TextView>(R.id.tv_comentarios_detalle).text = publicacion.comentariosCount.toString()
        view.findViewById<TextView>(R.id.tv_usuario_detalle).text = publicacion.usuario
        view.findViewById<TextView>(R.id.tv_restaurante_detalle).text = publicacion.restaurante
        view.findViewById<TextView>(R.id.tv_descripcion_detalle).text = publicacion.descripcion
        view.findViewById<TextView>(R.id.tv_titulo_comentarios).text =
            "Comentarios (${publicacion.comentariosCount})"
        if (::comentarioAdapter.isInitialized) {
            comentarioAdapter.submitList(publicacion.comentarios)
        }
    }
}