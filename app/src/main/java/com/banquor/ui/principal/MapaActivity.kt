package com.banquor.ui.principal

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.banquor.R
import com.banquor.ui.principal.fragments.FiltrosAvanzadosFragment
import com.banquor.ui.restaurantes.DetalleRestauranteActivity
import com.banquor.ui.restaurantes.data.RestauranteRepository
import com.banquor.ui.restaurantes.model.Restaurante
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions

class MapaActivity : AppCompatActivity(), OnMapReadyCallback {

    companion object {
        const val EXTRA_QUERY = "extra_query"
    }

    private var mapa: GoogleMap? = null
    private var restaurantes: List<Restaurante> = emptyList()
    private var restauranteSeleccionado: Restaurante? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_mapa)

        val query = intent.getStringExtra(EXTRA_QUERY) ?: ""
        restaurantes = RestauranteRepository.buscarRestaurantes(
            query, FiltrosAvanzadosFragment.filtrosActuales
        )
        if (restaurantes.isEmpty()) {
            restaurantes = RestauranteRepository.obtenerTodosRestaurantes()
        }

        findViewById<ImageButton>(R.id.btn_atras_mapa).setOnClickListener { finish() }
        findViewById<Button>(R.id.btn_ver_lista).setOnClickListener { finish() }

        findViewById<LinearLayout>(R.id.card_restaurante_seleccionado).setOnClickListener {
            restauranteSeleccionado?.let { r ->
                val intent = Intent(this, DetalleRestauranteActivity::class.java).apply {
                    putExtra(DetalleRestauranteActivity.EXTRA_RESTAURANTE_ID, r.id)
                }
                startActivity(intent)
            }
        }

        val mapFragment = supportFragmentManager.findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)
    }

    override fun onMapReady(googleMap: GoogleMap) {
        mapa = googleMap

        // Centrar en el promedio de las posiciones (o CDMX)
        val centro = if (restaurantes.isNotEmpty()) {
            val latProm = restaurantes.map { it.latitud }.average()
            val lngProm = restaurantes.map { it.longitud }.average()
            LatLng(latProm, lngProm)
        } else LatLng(19.4326, -99.1332)
        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(centro, 13.5f))

        // Agregar pines
        restaurantes.forEach { r ->
            val marker = googleMap.addMarker(
                MarkerOptions()
                    .position(LatLng(r.latitud, r.longitud))
                    .title(r.nombre)
                    .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_ORANGE))
            )
            marker?.tag = r.id
        }

        googleMap.setOnMarkerClickListener { marker ->
            val idRestaurante = marker.tag as? Int ?: return@setOnMarkerClickListener false
            val r = restaurantes.firstOrNull { it.id == idRestaurante } ?: return@setOnMarkerClickListener false
            mostrarCard(r)
            googleMap.animateCamera(CameraUpdateFactory.newLatLngZoom(marker.position, 15f))
            true
        }

        googleMap.setOnMapClickListener {
            ocultarCard()
        }
    }

    private fun mostrarCard(r: Restaurante) {
        restauranteSeleccionado = r
        val card = findViewById<LinearLayout>(R.id.card_restaurante_seleccionado)
        card.visibility = View.VISIBLE
        findViewById<TextView>(R.id.tv_nombre_card_mapa).text = r.nombre
        findViewById<TextView>(R.id.tv_subtitulo_card_mapa).text =
            "${r.cocina} · ${r.distancia} de distancia"
        findViewById<TextView>(R.id.tv_rating_card_mapa).text =
            if (r.rating > 0) r.rating.toString() else "—"

        val img = findViewById<ImageView>(R.id.img_card_mapa)
        when {
            !r.imagenPortadaUri.isNullOrBlank() -> {
                try { img.setImageURI(Uri.parse(r.imagenPortadaUri)) }
                catch (_: Exception) { img.setImageResource(R.drawable.post_pizza) }
            }
            r.imagenPortadaRes != 0 -> img.setImageResource(r.imagenPortadaRes)
            else -> img.setImageResource(R.drawable.post_pizza)
        }
    }

    private fun ocultarCard() {
        restauranteSeleccionado = null
        findViewById<LinearLayout>(R.id.card_restaurante_seleccionado).visibility = View.GONE
    }
}