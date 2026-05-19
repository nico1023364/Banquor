package com.banquor.ui.restaurantes.fragments

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.restaurantes.DetalleRestauranteActivity
import com.banquor.ui.restaurantes.adapters.ResenaPreviewAdapter
import com.banquor.ui.restaurantes.data.RestauranteRepository
import com.banquor.ui.principal.MapaActivity
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions

class ResumenRestauranteFragment : Fragment(R.layout.fragment_resumen_restaurante) {

    companion object {
        private const val ARG_RESTAURANTE_ID = "restaurante_id"

        fun newInstance(restauranteId: Int): ResumenRestauranteFragment {
            val fragment = ResumenRestauranteFragment()
            fragment.arguments = Bundle().apply {
                putInt(ARG_RESTAURANTE_ID, restauranteId)
            }
            return fragment
        }
    }

    private var esFavorito = false
    private lateinit var resenasAdapter: ResenaPreviewAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val restauranteId = arguments?.getInt(ARG_RESTAURANTE_ID) ?: 1
        val restaurante = RestauranteRepository.obtenerRestaurante(restauranteId)

        // Datos del hero
        view.findViewById<TextView>(R.id.tv_nombre_restaurante_resumen).text = restaurante.nombre
        view.findViewById<TextView>(R.id.tv_subtitulo_restaurante_resumen).text = restaurante.subtitulo
        view.findViewById<TextView>(R.id.tv_rating_detalle).text = restaurante.rating.toString()

        // Distancia y dirección
        view.findViewById<TextView>(R.id.tv_distancia_detalle).text = restaurante.distancia
        view.findViewById<TextView>(R.id.tv_direccion_detalle).text = restaurante.direccion

        // Mini mapa con el pin del restaurante
        val mapFragment = childFragmentManager
            .findFragmentById(R.id.map_mini_detalle) as? SupportMapFragment
        mapFragment?.getMapAsync { googleMap ->
            val posicion = LatLng(restaurante.latitud, restaurante.longitud)

            // Desactivar interacciones (es un preview, no un mapa interactivo completo)
            googleMap.uiSettings.apply {
                setAllGesturesEnabled(false)
                isZoomControlsEnabled = false
                isMapToolbarEnabled = false
                isCompassEnabled = false
            }

            // Pin del restaurante
            googleMap.addMarker(
                MarkerOptions()
                    .position(posicion)
                    .title(restaurante.nombre)
                    .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_ORANGE))
            )

            // Centrar la cámara en el restaurante
            googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(posicion, 15f))

            // Al tocar el mini mapa → abrir la pantalla completa del mapa
            googleMap.setOnMapClickListener {
                startActivity(Intent(requireContext(), MapaActivity::class.java))
            }
            googleMap.setOnMarkerClickListener {
                startActivity(Intent(requireContext(), MapaActivity::class.java))
                true
            }
        }

        // Título de reseñas
        view.findViewById<TextView>(R.id.tv_resenas_titulo_detalle).text =
            getString(R.string.resenas_titulo, restaurante.totalResenas)

        // RecyclerView de reseñas preview
        resenasAdapter = ResenaPreviewAdapter()
        val recyclerResenas = view.findViewById<RecyclerView>(R.id.recycler_resenas_preview)
        recyclerResenas.layoutManager = LinearLayoutManager(requireContext())
        recyclerResenas.adapter = resenasAdapter
        resenasAdapter.submitList(
            RestauranteRepository.obtenerResenasPreview(restauranteId, limite = 2)
        )

        // ---- Listeners ----

        view.findViewById<ImageButton>(R.id.btn_atras_detalle).setOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }

        view.findViewById<ImageButton>(R.id.btn_compartir_detalle).setOnClickListener {
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(
                    Intent.EXTRA_TEXT,
                    "Mira este restaurante en Banquor: ${restaurante.nombre} - ${restaurante.direccion}"
                )
            }
            startActivity(Intent.createChooser(intent, getString(R.string.compartir)))
        }

        view.findViewById<ImageButton>(R.id.btn_favorito_detalle).setOnClickListener {
            esFavorito = !esFavorito
            Toast.makeText(
                requireContext(),
                if (esFavorito) "Agregado a favoritos" else "Quitado de favoritos",
                Toast.LENGTH_SHORT
            ).show()
        }

        view.findViewById<LinearLayout>(R.id.chip_llamar).setOnClickListener {
            if (restaurante.telefono.isNotBlank()) {
                val intent = Intent(Intent.ACTION_DIAL).apply {
                    data = Uri.parse("tel:${restaurante.telefono}")
                }
                startActivity(intent)
            } else {
                Toast.makeText(requireContext(), "Teléfono no disponible", Toast.LENGTH_SHORT).show()
            }
        }

        view.findViewById<LinearLayout>(R.id.chip_abierto).setOnClickListener {
            val mensaje = if (restaurante.abierto) "Abierto ahora" else "Cerrado"
            Toast.makeText(requireContext(), mensaje, Toast.LENGTH_SHORT).show()
        }

        view.findViewById<LinearLayout>(R.id.chip_distancia).setOnClickListener {
            Toast.makeText(
                requireContext(),
                "A ${restaurante.distancia} de tu ubicación",
                Toast.LENGTH_SHORT
            ).show()
        }

        view.findViewById<Button>(R.id.btn_como_llegar).setOnClickListener {
            val uri = Uri.parse("geo:0,0?q=${Uri.encode(restaurante.direccion)}")
            val intent = Intent(Intent.ACTION_VIEW, uri)
            intent.setPackage("com.google.android.apps.maps")
            try {
                startActivity(intent)
            } catch (e: Exception) {
                startActivity(
                    Intent(
                        Intent.ACTION_VIEW, Uri.parse(
                            "https://www.google.com/maps/search/?api=1&query=${Uri.encode(restaurante.direccion)}"
                        )
                    )
                )
            }
        }

        view.findViewById<LinearLayout>(R.id.btn_ver_todas_resenas).setOnClickListener {
            (activity as? DetalleRestauranteActivity)?.abrirSeccion(
                DetalleRestauranteActivity.SECTION_RESENAS,
                restauranteId
            )
        }
        view.findViewById<Button>(R.id.btn_ir_menu).setOnClickListener {
            (activity as? DetalleRestauranteActivity)?.abrirSeccion(
                DetalleRestauranteActivity.SECTION_MENU,
                restauranteId
            )
        }

        view.findViewById<Button>(R.id.btn_ir_fotos).setOnClickListener {
            (activity as? DetalleRestauranteActivity)?.abrirSeccion(
                DetalleRestauranteActivity.SECTION_GALERIA,
                restauranteId
            )
        }
    }
    override fun onResume() {
        super.onResume()
        val restaurante = RestauranteRepository.obtenerRestaurante(
            arguments?.getInt("restaurante_id") ?: 1
        )
        view?.findViewById<TextView>(R.id.tv_resenas_titulo_detalle)?.text =
            getString(R.string.resenas_titulo, restaurante.totalResenas)
        // Refrescar las 2 reseñas preview
        if (::resenasAdapter.isInitialized) {
            resenasAdapter.submitList(
                RestauranteRepository.obtenerResenasPreview(
                    arguments?.getInt("restaurante_id") ?: 1,
                    limite = 2
                )
            )
        }
    }
}