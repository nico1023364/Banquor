package com.banquor.ui.principal.fragments.notificaciones

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.principal.adapters.notificaciones.NotificacionesAdapter
import com.banquor.ui.principal.data.notificaciones.NotificacionesRepository

class NotificacionesFragment : Fragment(R.layout.fragment_notificaciones) {

    private lateinit var notificacionesAdapter: NotificacionesAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recycler = view.findViewById<RecyclerView>(R.id.recycler_notificaciones)

        notificacionesAdapter = NotificacionesAdapter()

        recycler.layoutManager = LinearLayoutManager(requireContext())
        recycler.adapter = notificacionesAdapter

        cargarNotificaciones()
    }

    private fun cargarNotificaciones() {
        val notificaciones = NotificacionesRepository.obtenerNotificaciones()
        notificacionesAdapter.submitList(notificaciones)
    }
}