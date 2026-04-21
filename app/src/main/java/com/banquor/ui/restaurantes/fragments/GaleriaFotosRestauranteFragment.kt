package com.banquor.ui.restaurantes.fragments

import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.restaurantes.adapters.CategoriaRestauranteAdapter
import com.banquor.ui.restaurantes.adapters.GaleriaFotosRestauranteAdapter
import com.banquor.ui.restaurantes.data.RestauranteRepository

class GaleriaFotosRestauranteFragment : Fragment(R.layout.fragment_galeria_fotos_restaurante) {

    companion object {
        private const val ARG_RESTAURANTE_ID = "restaurante_id"

        fun newInstance(restauranteId: Int): GaleriaFotosRestauranteFragment {
            val fragment = GaleriaFotosRestauranteFragment()
            fragment.arguments = Bundle().apply {
                putInt(ARG_RESTAURANTE_ID, restauranteId)
            }
            return fragment
        }
    }

    private lateinit var categoriasAdapter: CategoriaRestauranteAdapter
    private lateinit var fotosAdapter: GaleriaFotosRestauranteAdapter
    private var restauranteId: Int = 1

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        restauranteId = arguments?.getInt(ARG_RESTAURANTE_ID) ?: 1
        val restaurante = RestauranteRepository.obtenerRestaurante(restauranteId)

        view.findViewById<TextView>(R.id.tv_titulo_galeria).text = "Fotos"
        view.findViewById<TextView>(R.id.tv_subtitulo_galeria).text = "(47) ${restaurante.nombre}"

        view.findViewById<ImageButton>(R.id.btn_atras_galeria).setOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }

        categoriasAdapter = CategoriaRestauranteAdapter { categoria ->
            cargarFotos(categoria.id)
        }

        fotosAdapter = GaleriaFotosRestauranteAdapter()

        val recyclerCategorias = view.findViewById<RecyclerView>(R.id.recycler_categorias_fotos)
        recyclerCategorias.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        recyclerCategorias.adapter = categoriasAdapter

        val recyclerFotos = view.findViewById<RecyclerView>(R.id.recycler_fotos_restaurante)
        recyclerFotos.layoutManager = GridLayoutManager(requireContext(), 3)
        recyclerFotos.adapter = fotosAdapter

        val categorias = RestauranteRepository.obtenerCategoriasFotos()
        categoriasAdapter.submitList(categorias)

        val categoriaInicial = categorias.firstOrNull()?.id ?: "todas"
        cargarFotos(categoriaInicial)
    }

    private fun cargarFotos(categoriaId: String) {
        val fotos = RestauranteRepository.obtenerFotos(restauranteId, categoriaId)
        fotosAdapter.submitList(fotos)
    }
}