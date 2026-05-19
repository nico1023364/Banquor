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
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.banquor.R
import com.banquor.ui.restaurantes.data.RestauranteRepository
import com.banquor.ui.restaurantes.model.Resena

class EscribirResenaActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_RESTAURANTE_ID = "extra_restaurante_id"
    }

    private var ratingSeleccionado: Int = 0
    private var restauranteId: Int = 1
    private val estrellas = mutableListOf<ImageView>()
    private val fotosUriAgregadas = mutableListOf<String>()

    // Launcher del selector de fotos del sistema
    private val pickPhotoLauncher = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            // Pedimos permisos persistentes para poder leerla después
            try {
                contentResolver.takePersistableUriPermission(
                    it,
                    android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
            } catch (_: SecurityException) { /* algunos providers no lo permiten, no pasa nada */ }

            fotosUriAgregadas.add(it.toString())
            renderFotos()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_escribir_resena)

        restauranteId = intent.getIntExtra(EXTRA_RESTAURANTE_ID, 1)
        val restaurante = RestauranteRepository.obtenerRestaurante(restauranteId)

        findViewById<TextView>(R.id.tv_para_restaurante).text =
            getString(R.string.para_restaurante, restaurante.nombre)

        findViewById<ImageButton>(R.id.btn_atras_escribir_resena).setOnClickListener {
            finish()
        }

        estrellas.add(findViewById(R.id.star_1))
        estrellas.add(findViewById(R.id.star_2))
        estrellas.add(findViewById(R.id.star_3))
        estrellas.add(findViewById(R.id.star_4))
        estrellas.add(findViewById(R.id.star_5))

        estrellas.forEachIndexed { index, estrella ->
            estrella.setOnClickListener { seleccionarRating(index + 1) }
        }
        pintarEstrellas(0)

        findViewById<LinearLayout>(R.id.btn_agregar_foto).setOnClickListener {
            pickPhotoLauncher.launch("image/*")
        }

        findViewById<Button>(R.id.btn_publicar_resena).setOnClickListener {
            intentarPublicar()
        }
    }

    private fun seleccionarRating(rating: Int) {
        ratingSeleccionado = rating
        pintarEstrellas(rating)
        findViewById<TextView>(R.id.tv_rating_label).text = when (rating) {
            1 -> getString(R.string.rating_pesimo)
            2 -> getString(R.string.rating_regular)
            3 -> getString(R.string.rating_bueno)
            4 -> getString(R.string.rating_muy_bueno)
            5 -> getString(R.string.rating_excelente)
            else -> getString(R.string.toca_para_calificar)
        }
    }

    private fun pintarEstrellas(rating: Int) {
        estrellas.forEachIndexed { index, estrella ->
            estrella.setColorFilter(
                ContextCompat.getColor(
                    this,
                    if (index < rating) R.color.secondary else R.color.strokes_inputs
                )
            )
        }
    }

    private fun renderFotos() {
        val container = findViewById<LinearLayout>(R.id.ll_fotos_escribir_resena)
        while (container.childCount > 1) container.removeViewAt(1)

        val density = resources.displayMetrics.density
        fotosUriAgregadas.forEachIndexed { index, uriString ->
            val frame = FrameLayout(this).apply {
                layoutParams = LinearLayout.LayoutParams(
                    (90 * density).toInt(), (90 * density).toInt()
                ).apply { marginStart = (8 * density).toInt() }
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

    private fun intentarPublicar() {
        val comentario = findViewById<EditText>(R.id.et_comentario_resena).text.toString().trim()

        if (ratingSeleccionado == 0) {
            Toast.makeText(this, getString(R.string.error_sin_calificacion), Toast.LENGTH_SHORT).show()
            return
        }
        if (comentario.length < 10) {
            Toast.makeText(this, getString(R.string.error_comentario_corto), Toast.LENGTH_SHORT).show()
            return
        }

        // Guardamos la reseña en el repositorio
        val nuevaResena = Resena(
            id = 0, // el repo asigna el id
            restauranteId = restauranteId,
            usuario = "Tú", // En el futuro: el nombre del usuario logueado
            avatarRes = R.drawable.user_profile_placeholder,
            rating = ratingSeleccionado,
            texto = comentario,
            tiempo = "Ahora",
            likes = 0,
            fotosUri = fotosUriAgregadas.toList()
        )
        RestauranteRepository.agregarResena(nuevaResena)

        Toast.makeText(this, getString(R.string.resena_publicada), Toast.LENGTH_SHORT).show()
        finish()
    }
}