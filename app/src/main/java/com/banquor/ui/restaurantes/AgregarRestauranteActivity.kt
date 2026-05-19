package com.banquor.ui.restaurantes

import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.PopupMenu
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.banquor.R
import com.banquor.ui.restaurantes.data.RestauranteRepository
import com.banquor.ui.restaurantes.model.Restaurante

class AgregarRestauranteActivity : AppCompatActivity() {

    private val categorias = listOf(
        "Italiana", "Mexicana", "Japonesa", "Mediterránea",
        "Mariscos", "Postres", "Café", "Otro"
    )

    private val rangosPrecio = listOf(
        "\$ (Económico)",
        "\$\$ (Moderado)",
        "\$\$\$ (Costoso)",
        "\$\$\$\$ (Lujo)"
    )

    private val fotosUriAgregadas = mutableListOf<String>()
    private var categoriaSeleccionada: String? = null
    private var rangoSeleccionado: String? = null
    private var ubicacionMarcada: Boolean = false

    private val pickPhotoLauncher = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            try {
                contentResolver.takePersistableUriPermission(
                    it,
                    android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
            } catch (_: SecurityException) { /* no pasa nada */ }
            fotosUriAgregadas.add(it.toString())
            renderFotos()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_agregar_restaurante)

        findViewById<ImageButton>(R.id.btn_cerrar_agregar_restaurante).setOnClickListener {
            finish()
        }

        findViewById<LinearLayout>(R.id.btn_agregar_foto_restaurante).setOnClickListener {
            pickPhotoLauncher.launch("image/*")
        }

        findViewById<LinearLayout>(R.id.dropdown_categoria).setOnClickListener { anchor ->
            mostrarMenu(anchor, categorias) { seleccion ->
                categoriaSeleccionada = seleccion
                findViewById<TextView>(R.id.tv_categoria_seleccionada).text = seleccion
            }
        }

        findViewById<LinearLayout>(R.id.dropdown_rango_precio).setOnClickListener { anchor ->
            mostrarMenu(anchor, rangosPrecio) { seleccion ->
                rangoSeleccionado = seleccion
                findViewById<TextView>(R.id.tv_rango_seleccionado).text = seleccion
            }
        }

        findViewById<LinearLayout>(R.id.btn_marcar_ubicacion).setOnClickListener {
            ubicacionMarcada = !ubicacionMarcada
            findViewById<TextView>(R.id.tv_marcar_ubicacion).text =
                if (ubicacionMarcada) getString(R.string.ubicacion_marcada)
                else getString(R.string.marcar_ubicacion_mapa)
        }

        findViewById<Button>(R.id.btn_guardar_restaurante).setOnClickListener {
            intentarGuardar()
        }
    }

    private fun mostrarMenu(
        anchor: android.view.View,
        opciones: List<String>,
        onSeleccion: (String) -> Unit
    ) {
        val popup = PopupMenu(this, anchor)
        opciones.forEachIndexed { index, opcion ->
            popup.menu.add(0, index, index, opcion)
        }
        popup.setOnMenuItemClickListener { item ->
            onSeleccion(opciones[item.itemId]); true
        }
        popup.show()
    }

    private fun renderFotos() {
        val container = findViewById<LinearLayout>(R.id.ll_fotos_agregar_restaurante)
        while (container.childCount > 1) container.removeViewAt(1)

        val density = resources.displayMetrics.density
        fotosUriAgregadas.forEachIndexed { index, uriString ->
            val frame = FrameLayout(this).apply {
                layoutParams = LinearLayout.LayoutParams(
                    (100 * density).toInt(), (100 * density).toInt()
                ).apply { marginStart = (10 * density).toInt() }
            }

            val imagen = ImageView(this).apply {
                layoutParams = FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.MATCH_PARENT,
                    FrameLayout.LayoutParams.MATCH_PARENT
                )
                scaleType = ImageView.ScaleType.CENTER_CROP
                setBackgroundResource(R.drawable.bg_image_post_rounded)
                clipToOutline = true
                try {
                    setImageURI(Uri.parse(uriString))
                } catch (e: Exception) {
                    setImageResource(R.drawable.post_pizza)
                }
            }
            frame.addView(imagen)

            val sizeX = (22 * density).toInt()
            val btnX = ImageView(this).apply {
                layoutParams = FrameLayout.LayoutParams(sizeX, sizeX).apply {
                    gravity = Gravity.TOP or Gravity.END
                    topMargin = (4 * density).toInt()
                    marginEnd = (4 * density).toInt()
                }
                setBackgroundResource(R.drawable.bg_foto_x_circular)
                setImageResource(R.drawable.ic_close_small)
                val pad = (4 * density).toInt()
                setPadding(pad, pad, pad, pad)
                isClickable = true
                isFocusable = true
                setOnClickListener {
                    fotosUriAgregadas.removeAt(index)
                    renderFotos()
                }
            }
            frame.addView(btnX)
            container.addView(frame)
        }
    }

    private fun intentarGuardar() {
        val nombre = findViewById<EditText>(R.id.et_nombre_restaurante).text.toString().trim()

        if (nombre.length < 3) {
            Toast.makeText(this, getString(R.string.error_nombre_corto), Toast.LENGTH_SHORT).show()
            return
        }
        if (categoriaSeleccionada == null) {
            Toast.makeText(this, getString(R.string.error_categoria), Toast.LENGTH_SHORT).show()
            return
        }
        if (rangoSeleccionado == null) {
            Toast.makeText(this, getString(R.string.error_rango_precio), Toast.LENGTH_SHORT).show()
            return
        }

        // Construir el restaurante con los datos del form
        val rangoLimpio = rangoSeleccionado!!.substringBefore(" ").trim()
        val nuevoRestaurante = Restaurante(
            id = 0, // el repo asigna el id
            nombre = nombre,
            subtitulo = "$categoriaSeleccionada · $rangoLimpio",
            cocina = categoriaSeleccionada!!,
            rangoPrecio = rangoLimpio,
            rating = 0.0,
            totalResenas = 0,
            distancia = "—",
            telefono = "",
            direccion = if (ubicacionMarcada) "Ubicación marcada" else "Sin ubicación",
            abierto = true,
            imagenPortadaUri = fotosUriAgregadas.firstOrNull(),
            fotosUri = fotosUriAgregadas.toList()
        )
        RestauranteRepository.agregarRestaurante(nuevoRestaurante)

        Toast.makeText(this, getString(R.string.restaurante_guardado), Toast.LENGTH_SHORT).show()
        finish()
    }
}