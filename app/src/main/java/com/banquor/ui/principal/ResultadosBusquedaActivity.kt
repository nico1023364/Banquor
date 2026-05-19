package com.banquor.ui.principal

import android.content.Intent
import android.os.Bundle
import android.view.KeyEvent
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.PopupMenu
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.principal.adapters.busqueda.ResultadoBusquedaAdapter
import com.banquor.ui.principal.fragments.FiltrosAvanzadosFragment
import com.banquor.ui.principal.model.busqueda.FiltrosBusqueda
import com.banquor.ui.restaurantes.DetalleRestauranteActivity
import com.banquor.ui.restaurantes.data.RestauranteRepository

class ResultadosBusquedaActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_QUERY = "extra_query"
        private const val ORDEN_RELEVANCIA = "relevancia"
        private const val ORDEN_CERCANOS = "cercanos"
        private const val ORDEN_MEJOR = "mejor"
    }

    private lateinit var adapter: ResultadoBusquedaAdapter
    private var queryActual: String = ""
    private var ordenActual: String = ORDEN_RELEVANCIA

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultados_busqueda)

        queryActual = intent.getStringExtra(EXTRA_QUERY) ?: ""
        findViewById<EditText>(R.id.et_busqueda_resultados).setText(queryActual)

        findViewById<ImageButton>(R.id.btn_atras_resultados).setOnClickListener { finish() }

        adapter = ResultadoBusquedaAdapter { restaurante ->
            val intent = Intent(this, DetalleRestauranteActivity::class.java).apply {
                putExtra(DetalleRestauranteActivity.EXTRA_RESTAURANTE_ID, restaurante.id)
            }
            startActivity(intent)
        }
        val recycler = findViewById<RecyclerView>(R.id.recycler_resultados)
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        // Buscar con Enter
        findViewById<EditText>(R.id.et_busqueda_resultados).setOnEditorActionListener { _, actionId, event ->
            val isEnter = actionId == EditorInfo.IME_ACTION_SEARCH ||
                    (event?.action == KeyEvent.ACTION_DOWN && event.keyCode == KeyEvent.KEYCODE_ENTER)
            if (isEnter) {
                queryActual = findViewById<EditText>(R.id.et_busqueda_resultados).text.toString().trim()
                cargarResultados()
                true
            } else false
        }

        // Filtros
        findViewById<ImageButton>(R.id.btn_filtros_resultados).setOnClickListener {
            FiltrosAvanzadosFragment.onFiltrosAplicadosListener = { _ ->
                cargarResultados()
            }
            FiltrosAvanzadosFragment.newInstance().show(supportFragmentManager, "FiltrosAvanzados")
        }

        // Dropdown orden
        findViewById<LinearLayout>(R.id.btn_orden_resultados).setOnClickListener { anchor ->
            mostrarOrden(anchor, findViewById(R.id.tv_orden_actual_resultados))
        }

        // Ver Mapa
        findViewById<Button>(R.id.btn_ver_mapa).setOnClickListener {
            val intent = Intent(this, MapaActivity::class.java).apply {
                putExtra(MapaActivity.EXTRA_QUERY, queryActual)
            }
            startActivity(intent)
        }

        cargarResultados()
    }

    private fun cargarResultados() {
        val filtros = FiltrosAvanzadosFragment.filtrosActuales
        var resultados = RestauranteRepository.buscarRestaurantes(queryActual, filtros)
        resultados = when (ordenActual) {
            ORDEN_CERCANOS -> resultados.sortedBy { it.distanciaKm }
            ORDEN_MEJOR -> resultados.sortedByDescending { it.rating }
            else -> resultados
        }
        adapter.submitList(resultados)

        findViewById<TextView>(R.id.tv_contador_resultados).text =
            getString(R.string.restaurantes_encontrados, resultados.size)
        findViewById<TextView>(R.id.tv_vacio_resultados).visibility =
            if (resultados.isEmpty()) View.VISIBLE else View.GONE
    }

    private fun mostrarOrden(anchor: View, tvOrden: TextView) {
        val popup = PopupMenu(this, anchor)
        popup.menu.add(0, 1, 0, getString(R.string.relevancia))
        popup.menu.add(0, 2, 1, getString(R.string.mas_cercanos))
        popup.menu.add(0, 3, 2, getString(R.string.mejor_rating))
        popup.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                1 -> { ordenActual = ORDEN_RELEVANCIA; tvOrden.text = getString(R.string.relevancia) }
                2 -> { ordenActual = ORDEN_CERCANOS; tvOrden.text = getString(R.string.mas_cercanos) }
                3 -> { ordenActual = ORDEN_MEJOR; tvOrden.text = getString(R.string.mejor_rating) }
            }
            cargarResultados()
            true
        }
        popup.show()
    }

    override fun onResume() {
        super.onResume()
        cargarResultados()
    }
}