package com.banquor.ui.principal

import android.content.Intent
import android.os.Bundle
import android.view.KeyEvent
import android.view.inputmethod.EditorInfo
import android.widget.EditText
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.principal.adapters.busqueda.BusquedaRecienteAdapter
import com.banquor.ui.principal.adapters.busqueda.ChipCategoriaAdapter
import com.banquor.ui.principal.data.busqueda.BusquedaRepository
import com.banquor.ui.principal.fragments.FiltrosAvanzadosFragment
import com.banquor.ui.restaurantes.adapters.RestauranteListAdapter
import com.banquor.ui.restaurantes.data.RestauranteRepository

class BusquedaActivity : AppCompatActivity() {

    private lateinit var recientesAdapter: BusquedaRecienteAdapter
    private lateinit var categoriasAdapter: ChipCategoriaAdapter
    private lateinit var tendenciasAdapter: RestauranteListAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_busqueda)

        // Recientes
        recientesAdapter = BusquedaRecienteAdapter(
            onClick = { reciente -> lanzarBusqueda(reciente.texto) },
            onEliminar = { reciente ->
                BusquedaRepository.eliminarReciente(reciente.id)
                cargarRecientes()
            }
        )
        val rvRecientes = findViewById<RecyclerView>(R.id.recycler_recientes)
        rvRecientes.layoutManager = LinearLayoutManager(this)
        rvRecientes.adapter = recientesAdapter

        // Categorías populares
        categoriasAdapter = ChipCategoriaAdapter(onClick = { categoria ->
            lanzarBusqueda(categoria.nombre)
        })
        val rvCategorias = findViewById<RecyclerView>(R.id.recycler_categorias_populares)
        rvCategorias.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rvCategorias.adapter = categoriasAdapter
        categoriasAdapter.submitList(BusquedaRepository.obtenerCategoriasPopulares())

        // Tendencias (usa el mismo adapter de listado de restaurantes)
        tendenciasAdapter = RestauranteListAdapter { restaurante ->
            val intent = Intent(this, com.banquor.ui.restaurantes.DetalleRestauranteActivity::class.java).apply {
                putExtra(
                    com.banquor.ui.restaurantes.DetalleRestauranteActivity.EXTRA_RESTAURANTE_ID,
                    restaurante.id
                )
            }
            startActivity(intent)
        }
        val rvTendencias = findViewById<RecyclerView>(R.id.recycler_tendencias)
        rvTendencias.layoutManager = LinearLayoutManager(this)
        rvTendencias.adapter = tendenciasAdapter
        tendenciasAdapter.submitList(RestauranteRepository.obtenerTodosRestaurantes().take(3))

        // EditText: enter / lupa del teclado
        val etBusqueda = findViewById<EditText>(R.id.et_busqueda)
        etBusqueda.setOnEditorActionListener { _, actionId, event ->
            val isEnter = actionId == EditorInfo.IME_ACTION_SEARCH ||
                    (event != null && event.action == KeyEvent.ACTION_DOWN && event.keyCode == KeyEvent.KEYCODE_ENTER)
            if (isEnter) {
                val texto = etBusqueda.text.toString().trim()
                if (texto.isNotBlank()) lanzarBusqueda(texto)
                true
            } else false
        }

        // Botón filtros: abrir bottom sheet
        findViewById<ImageButton>(R.id.btn_filtros).setOnClickListener {
            FiltrosAvanzadosFragment.newInstance().show(supportFragmentManager, "FiltrosAvanzados")
        }
    }

    override fun onResume() {
        super.onResume()
        cargarRecientes()
    }

    private fun cargarRecientes() {
        recientesAdapter.submitList(BusquedaRepository.obtenerRecientes())
    }

    private fun lanzarBusqueda(query: String) {
        BusquedaRepository.agregarReciente(query)
        val intent = Intent(this, ResultadosBusquedaActivity::class.java).apply {
            putExtra(ResultadosBusquedaActivity.EXTRA_QUERY, query)
        }
        startActivity(intent)
    }
}