package com.banquor.ui.principal.fragments.feed

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.principal.adapters.feed.HistoriaAdapter
import com.banquor.ui.principal.adapters.feed.PublicacionAdapter
import com.banquor.ui.principal.model.feed.Historia
import com.banquor.ui.principal.model.feed.Publicacion
import com.banquor.ui.publicaciones.DetallePublicacionActivity

class InicioFragment : Fragment(R.layout.fragment_inicio) {

    private val historias = listOf(
        Historia("Elena", R.drawable.story_elena),
        Historia("Marco", R.drawable.user_profile_placeholder),
        Historia("Sofía", R.drawable.user_profile_placeholder),
        Historia("Luis", R.drawable.user_profile_placeholder),
        Historia("Ana", R.drawable.user_profile_placeholder)
    )

    private val publicaciones = listOf(
        Publicacion(
            id = 1,
            restauranteId = 1,
            avatarRes = R.drawable.user_profile_placeholder,
            usuario = "Elena Fisher",
            restaurante = "La Trattoria",
            tiempo = "2h",
            imagenRes = R.drawable.post_pizza,
            rating = "5.0",
            likes = 124,
            comentarios = 18,
            descripcion = "¡La mejor pizza de la ciudad! La masa es absolutamente perfecta. 🍕"
        ),
        Publicacion(
            id = 2,
            restauranteId = 2,
            avatarRes = R.drawable.user_profile_placeholder,
            usuario = "Marco Rossi",
            restaurante = "Sweet Tooth",
            tiempo = "5h",
            imagenRes = R.drawable.post_dessert,
            rating = "4.8",
            likes = 87,
            comentarios = 9,
            descripcion = "Un postre increíble, muy recomendado para los amantes de lo dulce. 🍰"
        )
    )

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Botón de mensajes → abre Bandeja de Mensajes
        view.findViewById<android.widget.ImageView>(R.id.btn_mensajes_inicio).setOnClickListener {
            startActivity(Intent(requireContext(), com.banquor.ui.mensajes.BandejaMensajesActivity::class.java))
        }

        val recyclerHistorias = view.findViewById<RecyclerView>(R.id.recycler_historias)
        val recyclerPublicaciones = view.findViewById<RecyclerView>(R.id.recycler_publicaciones)

        recyclerHistorias.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        recyclerHistorias.adapter = HistoriaAdapter(historias) { _, position ->
            val intent = android.content.Intent(
                requireContext(),
                com.banquor.ui.social.VerHistoriaActivity::class.java
            )
            // Las historias están indexadas 1, 2, 3... en el repo
            intent.putExtra(
                com.banquor.ui.social.VerHistoriaActivity.EXTRA_HISTORIA_ID,
                position + 1
            )
            startActivity(intent)
        }

        recyclerPublicaciones.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)

        recyclerPublicaciones.adapter = PublicacionAdapter(publicaciones) { publicacionId ->
            val intent = Intent(requireContext(), DetallePublicacionActivity::class.java)
            intent.putExtra(DetallePublicacionActivity.EXTRA_PUBLICACION_ID, publicacionId)
            startActivity(intent)
        }
    }
}