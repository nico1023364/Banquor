package com.banquor.ui.perfil.fragments

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.perfil.adapters.FiltroGuardadosAdapter
import com.banquor.ui.perfil.adapters.GuardadosAdapter
import com.banquor.ui.perfil.data.GuardadosRepository
import com.banquor.ui.perfil.model.TipoGuardado
import com.banquor.ui.restaurantes.DetalleRestauranteActivity
import com.banquor.ui.social.CrearListaActivity
import com.banquor.ui.social.data.ListaRepository

class GuardadosFragment : Fragment(R.layout.fragment_guardados) {

    private lateinit var filtroAdapter: FiltroGuardadosAdapter
    private lateinit var guardadosAdapter: GuardadosAdapter
    private var tipoActual: TipoGuardado = TipoGuardado.RESTAURANTE

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        filtroAdapter = FiltroGuardadosAdapter { filtro ->
            tipoActual = filtro.id
            actualizarFab()
            cargarGuardados()
        }

        guardadosAdapter = GuardadosAdapter(
            onClick = { g ->
                if (g.tipo == TipoGuardado.RESTAURANTE && g.restauranteId > 0) {
                    val intent = Intent(requireContext(), DetalleRestauranteActivity::class.java).apply {
                        putExtra(DetalleRestauranteActivity.EXTRA_RESTAURANTE_ID, g.restauranteId)
                    }
                    startActivity(intent)
                } else {
                    Toast.makeText(requireContext(), g.nombre, Toast.LENGTH_SHORT).show()
                }
            },
            onBookmarkClick = { g ->
                GuardadosRepository.toggleGuardado(g.id)
                cargarGuardados()
                Toast.makeText(requireContext(), "Quitado de guardados", Toast.LENGTH_SHORT).show()
            }
        )

        val recyclerFiltros = view.findViewById<RecyclerView>(R.id.recycler_filtros_guardados)
        recyclerFiltros.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        recyclerFiltros.adapter = filtroAdapter

        val recyclerGuardados = view.findViewById<RecyclerView>(R.id.recycler_guardados)
        recyclerGuardados.layoutManager = LinearLayoutManager(requireContext())
        recyclerGuardados.adapter = guardadosAdapter

        val filtros = GuardadosRepository.obtenerFiltros()
        filtroAdapter.submitList(filtros)

        // FAB: solo visible en tab Listas
        view.findViewById<ImageButton>(R.id.fab_nueva_lista).setOnClickListener {
            startActivity(Intent(requireContext(), CrearListaActivity::class.java))
        }

        actualizarFab()
        cargarGuardados()
    }

    override fun onResume() {
        super.onResume()
        cargarGuardados()
    }

    private fun cargarGuardados() {
        val items = when (tipoActual) {
            TipoGuardado.LISTA -> {
                // En el tab Listas mostramos también las listas creadas por el usuario
                val baseGuardados = GuardadosRepository.obtenerGuardados(TipoGuardado.LISTA)
                val userListas = ListaRepository.obtenerListas().map { lista ->
                    com.banquor.ui.perfil.model.Guardado(
                        id = 1000 + lista.id,
                        restauranteId = 0,
                        tipo = TipoGuardado.LISTA,
                        nombre = lista.nombre,
                        categoria = if (lista.esPublica) "Pública · ${lista.restauranteIds.size} lugares"
                        else "Privada · ${lista.restauranteIds.size} lugares",
                        rating = "—",
                        estado = com.banquor.ui.perfil.model.EstadoGuardado.VISITADO,
                        imagenRes = if (lista.fotoPortadaRes != 0) lista.fotoPortadaRes
                        else com.banquor.R.drawable.post_dessert
                    )
                }
                userListas + baseGuardados
            }
            else -> GuardadosRepository.obtenerGuardados(tipoActual)
        }
        guardadosAdapter.submitList(items)
        view?.findViewById<TextView>(R.id.tv_vacio_guardados)?.visibility =
            if (items.isEmpty()) View.VISIBLE else View.GONE
    }

    private fun actualizarFab() {
        view?.findViewById<ImageButton>(R.id.fab_nueva_lista)?.visibility =
            if (tipoActual == TipoGuardado.LISTA) View.VISIBLE else View.GONE
    }
}