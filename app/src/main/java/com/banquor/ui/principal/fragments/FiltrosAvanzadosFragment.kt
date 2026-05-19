package com.banquor.ui.principal.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.SeekBar
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.principal.adapters.busqueda.ChipCategoriaAdapter
import com.banquor.ui.principal.data.busqueda.BusquedaRepository
import com.banquor.ui.principal.model.busqueda.FiltrosBusqueda
import com.banquor.ui.restaurantes.data.RestauranteRepository
import com.banquor.ui.restaurantes.model.CategoriaFiltro
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import androidx.appcompat.widget.SwitchCompat

class FiltrosAvanzadosFragment : BottomSheetDialogFragment() {

    companion object {
        fun newInstance(): FiltrosAvanzadosFragment = FiltrosAvanzadosFragment()
        // Filtros activos compartidos en memoria (luego puedes mover a un ViewModel)
        var filtrosActuales: FiltrosBusqueda = FiltrosBusqueda()
        var onFiltrosAplicadosListener: ((FiltrosBusqueda) -> Unit)? = null
    }

    private lateinit var cocinasAdapter: ChipCategoriaAdapter
    private lateinit var preciosAdapter: ChipCategoriaAdapter
    private lateinit var caracteristicasAdapter: ChipCategoriaAdapter

    private val estrellasViews = mutableListOf<ImageView>()
    private var ratingMinimo: Int = 0
    private var distanciaKm: Double = 5.0
    private var soloAbiertos: Boolean = false

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_filtros_avanzados, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Inicializar valores desde los filtros actuales
        ratingMinimo = filtrosActuales.calificacionMinima
        distanciaKm = filtrosActuales.distanciaMaximaKm
        soloAbiertos = filtrosActuales.soloAbiertos

        // Cocinas
        val cocinasData = BusquedaRepository.obtenerCocinasFiltro().map {
            CategoriaFiltro(it.lowercase(), it, filtrosActuales.cocinas.contains(it))
        }
        cocinasAdapter = ChipCategoriaAdapter(toggleable = true, onClick = { actualizarContador(view) })
        val rvCocinas = view.findViewById<RecyclerView>(R.id.recycler_cocinas_filtro)
        rvCocinas.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        rvCocinas.adapter = cocinasAdapter
        cocinasAdapter.submitList(cocinasData)

        // Precios
        val preciosData = BusquedaRepository.obtenerRangosPrecioFiltro().map {
            CategoriaFiltro(it, it, filtrosActuales.rangosPrecio.contains(it))
        }
        preciosAdapter = ChipCategoriaAdapter(toggleable = true, onClick = { actualizarContador(view) })
        val rvPrecios = view.findViewById<RecyclerView>(R.id.recycler_precios_filtro)
        rvPrecios.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        rvPrecios.adapter = preciosAdapter
        preciosAdapter.submitList(preciosData)

        // Características
        val caractData = BusquedaRepository.obtenerCaracteristicasFiltro().map {
            CategoriaFiltro(it.lowercase(), it, filtrosActuales.caracteristicas.contains(it))
        }
        caracteristicasAdapter = ChipCategoriaAdapter(toggleable = true, onClick = { actualizarContador(view) })
        val rvCaract = view.findViewById<RecyclerView>(R.id.recycler_caracteristicas_filtro)
        rvCaract.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        rvCaract.adapter = caracteristicasAdapter
        caracteristicasAdapter.submitList(caractData)

        // Distancia
        val tvDistancia = view.findViewById<TextView>(R.id.tv_distancia_valor)
        val seekbar = view.findViewById<SeekBar>(R.id.seekbar_distancia)
        seekbar.progress = distanciaKm.toInt().coerceAtLeast(1)
        tvDistancia.text = "${distanciaKm.toInt()} km"
        seekbar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar?, progress: Int, fromUser: Boolean) {
                distanciaKm = progress.coerceAtLeast(1).toDouble()
                tvDistancia.text = "${distanciaKm.toInt()} km"
                actualizarContador(view)
            }
            override fun onStartTrackingTouch(sb: SeekBar?) {}
            override fun onStopTrackingTouch(sb: SeekBar?) {}
        })

        // Estrellas
        val llEstrellas = view.findViewById<LinearLayout>(R.id.ll_estrellas_filtro)
        estrellasViews.clear()
        val density = resources.displayMetrics.density
        for (i in 1..5) {
            val estrella = ImageView(requireContext()).apply {
                layoutParams = LinearLayout.LayoutParams((34 * density).toInt(), (34 * density).toInt()).apply {
                    marginStart = if (i == 1) 0 else (6 * density).toInt()
                }
                setImageResource(R.drawable.ic_star_filled)
                isClickable = true
                isFocusable = true
                setOnClickListener {
                    ratingMinimo = if (ratingMinimo == i) 0 else i
                    pintarEstrellas()
                    actualizarContador(view)
                }
            }
            llEstrellas.addView(estrella)
            estrellasViews.add(estrella)
        }
        pintarEstrellas()

        // Switch
        val switchAbierto = view.findViewById<SwitchCompat>(R.id.switch_abierto)
        switchAbierto.isChecked = soloAbiertos
        switchAbierto.setOnCheckedChangeListener { _, isChecked ->
            soloAbiertos = isChecked
            actualizarContador(view)
        }

        // Limpiar
        view.findViewById<TextView>(R.id.btn_limpiar_filtros).setOnClickListener {
            cocinasAdapter.submitList(cocinasData.map { it.copy(seleccionada = false) })
            preciosAdapter.submitList(preciosData.map { it.copy(seleccionada = false) })
            caracteristicasAdapter.submitList(caractData.map { it.copy(seleccionada = false) })
            ratingMinimo = 0
            pintarEstrellas()
            distanciaKm = 5.0
            seekbar.progress = 5
            tvDistancia.text = "5 km"
            switchAbierto.isChecked = false
            actualizarContador(view)
        }

        // Mostrar resultados
        view.findViewById<Button>(R.id.btn_mostrar_resultados).setOnClickListener {
            aplicarFiltros()
            dismiss()
        }

        actualizarContador(view)
    }

    private fun pintarEstrellas() {
        estrellasViews.forEachIndexed { idx, estrella ->
            estrella.setColorFilter(
                ContextCompat.getColor(
                    requireContext(),
                    if (idx < ratingMinimo) R.color.secondary else R.color.strokes_inputs
                )
            )
        }
    }

    private fun construirFiltros(): FiltrosBusqueda = FiltrosBusqueda(
        cocinas = cocinasAdapter.getSeleccionadas(),
        rangosPrecio = preciosAdapter.getSeleccionadas(),
        distanciaMaximaKm = distanciaKm,
        calificacionMinima = ratingMinimo,
        caracteristicas = caracteristicasAdapter.getSeleccionadas(),
        soloAbiertos = soloAbiertos
    )

    private fun actualizarContador(view: View) {
        val filtros = construirFiltros()
        val count = RestauranteRepository.buscarRestaurantes(filtros = filtros).size
        view.findViewById<Button>(R.id.btn_mostrar_resultados).text =
            getString(R.string.mostrar_resultados, count)
    }

    private fun aplicarFiltros() {
        filtrosActuales = construirFiltros()
        onFiltrosAplicadosListener?.invoke(filtrosActuales)
    }
}