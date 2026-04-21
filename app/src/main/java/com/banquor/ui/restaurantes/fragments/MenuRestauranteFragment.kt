package com.banquor.ui.restaurantes.fragments

import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.restaurantes.adapters.CategoriaRestauranteAdapter
import com.banquor.ui.restaurantes.adapters.MenuRestauranteAdapter
import com.banquor.ui.restaurantes.data.RestauranteRepository

class MenuRestauranteFragment : Fragment(R.layout.fragment_menu_restaurante) {

    companion object {
        private const val ARG_RESTAURANTE_ID = "restaurante_id"

        fun newInstance(restauranteId: Int): MenuRestauranteFragment {
            val fragment = MenuRestauranteFragment()
            fragment.arguments = Bundle().apply {
                putInt(ARG_RESTAURANTE_ID, restauranteId)
            }
            return fragment
        }
    }

    private lateinit var categoriasAdapter: CategoriaRestauranteAdapter
    private lateinit var menuAdapter: MenuRestauranteAdapter
    private var restauranteId: Int = 1

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        restauranteId = arguments?.getInt(ARG_RESTAURANTE_ID) ?: 1
        val restaurante = RestauranteRepository.obtenerRestaurante(restauranteId)

        view.findViewById<TextView>(R.id.tv_titulo_menu_restaurante).text = "Menú"
        view.findViewById<TextView>(R.id.tv_subtitulo_menu_restaurante).text = restaurante.nombre

        view.findViewById<ImageButton>(R.id.btn_atras_menu_restaurante).setOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }

        categoriasAdapter = CategoriaRestauranteAdapter { categoria ->
            cargarPlatos(categoria.id)
        }

        menuAdapter = MenuRestauranteAdapter()

        val recyclerCategorias = view.findViewById<RecyclerView>(R.id.recycler_categorias_menu)
        recyclerCategorias.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        recyclerCategorias.adapter = categoriasAdapter

        val recyclerMenu = view.findViewById<RecyclerView>(R.id.recycler_menu_restaurante)
        recyclerMenu.layoutManager = LinearLayoutManager(requireContext())
        recyclerMenu.adapter = menuAdapter

        val categorias = RestauranteRepository.obtenerCategoriasMenu()
        categoriasAdapter.submitList(categorias)

        val categoriaInicial = categorias.firstOrNull()?.id ?: "entradas"
        cargarPlatos(categoriaInicial)
    }

    private fun cargarPlatos(categoriaId: String) {
        val platos = RestauranteRepository.obtenerPlatos(restauranteId, categoriaId)
        menuAdapter.submitList(platos)
    }
}