package com.banquor.ui.social

import android.net.Uri
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.restaurantes.data.RestauranteRepository
import com.banquor.ui.social.adapters.RestauranteSeleccionableAdapter
import com.banquor.ui.social.data.ListaRepository
import com.banquor.ui.social.model.Lista

class CrearListaActivity : AppCompatActivity() {

    private var esPublica: Boolean = true
    private var portadaUri: String? = null
    private lateinit var adapter: RestauranteSeleccionableAdapter

    private val pickPhotoLauncher = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            try {
                contentResolver.takePersistableUriPermission(
                    it,
                    android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
            } catch (_: SecurityException) { }
            portadaUri = it.toString()
            mostrarPortada(it)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_crear_lista)

        findViewById<ImageButton>(R.id.btn_cerrar_crear_lista).setOnClickListener { finish() }

        findViewById<FrameLayout>(R.id.btn_agregar_portada).setOnClickListener {
            pickPhotoLauncher.launch("image/*")
        }

        // Toggle Pública / Privada
        val btnPublica = findViewById<TextView>(R.id.btn_publica)
        val btnPrivada = findViewById<TextView>(R.id.btn_privada)
        btnPublica.setOnClickListener { setPrivacidad(true, btnPublica, btnPrivada) }
        btnPrivada.setOnClickListener { setPrivacidad(false, btnPublica, btnPrivada) }

        // Lista de restaurantes seleccionables
        adapter = RestauranteSeleccionableAdapter { /* onToggle no-op */ }
        val recycler = findViewById<RecyclerView>(R.id.recycler_restaurantes_lista)
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter
        adapter.submitList(RestauranteRepository.obtenerTodosRestaurantes())

        // Search en vivo
        findViewById<EditText>(R.id.et_buscar_restaurante_lista).addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val query = s?.toString()?.trim() ?: ""
                adapter.submitList(RestauranteRepository.buscarRestaurantes(query))
            }
            override fun beforeTextChanged(s: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(s: CharSequence?, p1: Int, p2: Int, p3: Int) {}
        })

        findViewById<TextView>(R.id.btn_crear_lista).setOnClickListener { intentarCrear() }
    }

    private fun setPrivacidad(publica: Boolean, btnPublica: TextView, btnPrivada: TextView) {
        esPublica = publica
        if (publica) {
            btnPublica.setBackgroundResource(R.drawable.bg_segmented_left)
            btnPublica.setTextColor(getColor(R.color.white))
            btnPrivada.setBackgroundResource(R.drawable.bg_segmented_unselected_right)
            btnPrivada.setTextColor(getColor(R.color.text))
        } else {
            btnPublica.setBackgroundResource(R.drawable.bg_segmented_unselected_left)
            btnPublica.setTextColor(getColor(R.color.text))
            btnPrivada.setBackgroundResource(R.drawable.bg_segmented_right)
            btnPrivada.setTextColor(getColor(R.color.white))
        }
    }

    private fun mostrarPortada(uri: Uri) {
        val img = findViewById<ImageView>(R.id.img_portada_lista)
        val placeholder = findViewById<LinearLayout>(R.id.ll_portada_placeholder)
        try {
            img.setImageURI(uri)
            img.visibility = View.VISIBLE
            placeholder.visibility = View.GONE
        } catch (e: Exception) {
            Toast.makeText(this, "No se pudo cargar la imagen", Toast.LENGTH_SHORT).show()
        }
    }

    private fun intentarCrear() {
        val nombre = findViewById<EditText>(R.id.et_nombre_lista).text.toString().trim()
        val descripcion = findViewById<EditText>(R.id.et_descripcion_lista).text.toString().trim()
        val seleccionados = adapter.obtenerSeleccionados()

        if (nombre.length < 3) {
            Toast.makeText(this, getString(R.string.error_nombre_lista_corto), Toast.LENGTH_SHORT).show()
            return
        }
        if (seleccionados.isEmpty()) {
            Toast.makeText(this, getString(R.string.error_sin_restaurantes_lista), Toast.LENGTH_SHORT).show()
            return
        }

        ListaRepository.agregarLista(
            Lista(
                id = 0,
                nombre = nombre,
                descripcion = descripcion,
                fotoPortadaUri = portadaUri,
                esPublica = esPublica,
                restauranteIds = seleccionados
            )
        )

        Toast.makeText(this, getString(R.string.lista_creada), Toast.LENGTH_SHORT).show()
        finish()
    }
}