package com.banquor.ui.perfil.fragments

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.perfil.adapters.FiltroGuardadosAdapter
import com.banquor.ui.perfil.adapters.GuardadosAdapter
import com.banquor.ui.perfil.data.GuardadosRepository
import com.banquor.ui.perfil.model.TipoGuardado

class GuardadosFragment : Fragment(R.layout.fragment_guardados) {

    private lateinit var filtroAdapter: FiltroGuardadosAdapter
    private lateinit var guardadosAdapter: GuardadosAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        filtroAdapter = FiltroGuardadosAdapter { filtro ->
            cargarGuardados(filtro.id)
        }

        guardadosAdapter = GuardadosAdapter()

        val recyclerFiltros = view.findViewById<RecyclerView>(R.id.recycler_filtros_guardados)
        recyclerFiltros.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        recyclerFiltros.adapter = filtroAdapter

        val recyclerGuardados = view.findViewById<RecyclerView>(R.id.recycler_guardados)
        recyclerGuardados.layoutManager = LinearLayoutManager(requireContext())
        recyclerGuardados.adapter = guardadosAdapter

        val filtros = GuardadosRepository.obtenerFiltros()
        filtroAdapter.submitList(filtros)

        cargarGuardados(TipoGuardado.RESTAURANTE)
    }

    private fun cargarGuardados(tipo: TipoGuardado) {
        val items = GuardadosRepository.obtenerGuardados(tipo)
        guardadosAdapter.submitList(items)
    }
}