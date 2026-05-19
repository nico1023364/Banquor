package com.banquor.ui.restaurantes.fragments

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.PopupMenu
import android.widget.ProgressBar
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.restaurantes.EscribirResenaActivity
import com.banquor.ui.restaurantes.adapters.ResenaCompletaAdapter
import com.banquor.ui.restaurantes.data.RestauranteRepository
import com.banquor.ui.restaurantes.model.Resena

class TodasLasResenasFragment : Fragment(R.layout.fragment_todas_las_resenas) {

    companion object {
        private const val ARG_RESTAURANTE_ID = "restaurante_id"

        fun newInstance(restauranteId: Int): TodasLasResenasFragment {
            val fragment = TodasLasResenasFragment()
            fragment.arguments = Bundle().apply {
                putInt(ARG_RESTAURANTE_ID, restauranteId)
            }
            return fragment
        }

        private const val ORDEN_RECIENTES = "recientes"
        private const val ORDEN_MEJOR = "mejor"
        private const val ORDEN_PEOR = "peor"
    }

    private lateinit var adapter: ResenaCompletaAdapter
    private var restauranteId: Int = 1
    private var ordenActual: String = ORDEN_RECIENTES

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        restauranteId = arguments?.getInt(ARG_RESTAURANTE_ID) ?: 1
        val restaurante = RestauranteRepository.obtenerRestaurante(restauranteId)

        // Header
        view.findViewById<TextView>(R.id.tv_total_resenas_header).text =
            "(${restaurante.totalResenas})"
        view.findViewById<TextView>(R.id.tv_rating_promedio).text =
            restaurante.rating.toString()
        view.findViewById<TextView>(R.id.tv_total_resenas_card).text =
            getString(R.string.total_resenas, restaurante.totalResenas)

        // Botón atrás
        view.findViewById<ImageButton>(R.id.btn_atras_resenas).setOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }

        // Estrellas promedio
        pintarEstrellasPromedio(
            view.findViewById(R.id.ll_estrellas_promedio),
            restaurante.rating
        )

        // Barras de distribución
        pintarDistribucion(view)

        // RecyclerView
        adapter = ResenaCompletaAdapter()
        val recycler = view.findViewById<RecyclerView>(R.id.recycler_resenas_completas)
        recycler.layoutManager = LinearLayoutManager(requireContext())
        recycler.adapter = adapter
        cargarResenas()

        // Dropdown de orden
        view.findViewById<LinearLayout>(R.id.btn_ordenar_resenas).setOnClickListener { anchor ->
            mostrarMenuOrden(anchor, view.findViewById(R.id.tv_orden_actual))
        }

        // FAB Escribir Reseña
        view.findViewById<LinearLayout>(R.id.btn_escribir_resena_fab).setOnClickListener {
            val intent = Intent(requireContext(), EscribirResenaActivity::class.java).apply {
                putExtra(EscribirResenaActivity.EXTRA_RESTAURANTE_ID, restauranteId)
            }
            startActivity(intent)
        }
    }

    private fun pintarEstrellasPromedio(contenedor: LinearLayout, rating: Double) {
        contenedor.removeAllViews()
        val ratingInt = rating.toInt()
        for (i in 1..5) {
            val estrella = ImageView(requireContext()).apply {
                layoutParams = LinearLayout.LayoutParams(36, 36).apply {
                    marginStart = if (i == 1) 0 else 4
                }
                setImageResource(R.drawable.ic_star_filled)
                setColorFilter(
                    ContextCompat.getColor(
                        requireContext(),
                        if (i <= ratingInt) R.color.secondary else R.color.strokes_inputs
                    )
                )
            }
            contenedor.addView(estrella)
        }
    }

    private fun pintarDistribucion(view: View) {
        val distribucion = RestauranteRepository.obtenerDistribucionRating(restauranteId)
        val total = distribucion.values.sum().takeIf { it > 0 } ?: 1

        view.findViewById<ProgressBar>(R.id.pb_dist_5).progress =
            ((distribucion[5] ?: 0) * 100) / total
        view.findViewById<ProgressBar>(R.id.pb_dist_4).progress =
            ((distribucion[4] ?: 0) * 100) / total
        view.findViewById<ProgressBar>(R.id.pb_dist_3).progress =
            ((distribucion[3] ?: 0) * 100) / total
        view.findViewById<ProgressBar>(R.id.pb_dist_2).progress =
            ((distribucion[2] ?: 0) * 100) / total
        view.findViewById<ProgressBar>(R.id.pb_dist_1).progress =
            ((distribucion[1] ?: 0) * 100) / total
    }

    private fun cargarResenas() {
        val resenas = RestauranteRepository.obtenerResenas(restauranteId)
        val ordenadas: List<Resena> = when (ordenActual) {
            ORDEN_MEJOR -> resenas.sortedByDescending { it.rating }
            ORDEN_PEOR -> resenas.sortedBy { it.rating }
            else -> resenas // recientes = el orden del repo
        }
        adapter.submitList(ordenadas)
    }

    private fun mostrarMenuOrden(anchor: View, tvOrden: TextView) {
        val popup = PopupMenu(requireContext(), anchor)
        popup.menu.add(0, 1, 0, getString(R.string.mas_recientes))
        popup.menu.add(0, 2, 1, getString(R.string.mejor_calificadas))
        popup.menu.add(0, 3, 2, getString(R.string.peor_calificadas))
        popup.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                1 -> {
                    ordenActual = ORDEN_RECIENTES
                    tvOrden.text = getString(R.string.mas_recientes)
                }
                2 -> {
                    ordenActual = ORDEN_MEJOR
                    tvOrden.text = getString(R.string.mejor_calificadas)
                }
                3 -> {
                    ordenActual = ORDEN_PEOR
                    tvOrden.text = getString(R.string.peor_calificadas)
                }
            }
            cargarResenas()
            true
        }
        popup.show()
    }

    override fun onResume() {
        super.onResume()
        // Refrescar contador del header
        val restaurante = RestauranteRepository.obtenerRestaurante(restauranteId)
        view?.findViewById<TextView>(R.id.tv_total_resenas_header)?.text = "(${restaurante.totalResenas})"
        view?.findViewById<TextView>(R.id.tv_total_resenas_card)?.text =
            getString(R.string.total_resenas, restaurante.totalResenas)
        view?.let { pintarDistribucion(it) }
        cargarResenas()
    }
}