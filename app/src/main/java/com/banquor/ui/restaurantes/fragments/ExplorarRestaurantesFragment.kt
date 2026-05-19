package com.banquor.ui.restaurantes.fragments

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.restaurantes.DetalleRestauranteActivity
import com.banquor.ui.restaurantes.adapters.RestauranteListAdapter
import com.banquor.ui.restaurantes.data.RestauranteRepository

class ExplorarRestaurantesFragment : Fragment(R.layout.fragment_explorar_restaurantes) {

    private lateinit var adapter: RestauranteListAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = RestauranteListAdapter { restaurante ->
            val intent = Intent(requireContext(), DetalleRestauranteActivity::class.java).apply {
                putExtra(DetalleRestauranteActivity.EXTRA_RESTAURANTE_ID, restaurante.id)
                putExtra(
                    DetalleRestauranteActivity.EXTRA_SECTION,
                    DetalleRestauranteActivity.SECTION_DETALLE
                )
            }
            startActivity(intent)
        }

        val recycler = view.findViewById<RecyclerView>(R.id.recycler_explorar_restaurantes)
        recycler.layoutManager = LinearLayoutManager(requireContext())
        recycler.adapter = adapter

        cargar()
    }

    override fun onResume() {
        super.onResume()
        cargar()
    }

    private fun cargar() {
        val lista = RestauranteRepository.obtenerTodosRestaurantes()
        adapter.submitList(lista)
        view?.findViewById<TextView>(R.id.tv_vacio_explorar)?.visibility =
            if (lista.isEmpty()) View.VISIBLE else View.GONE
    }
}