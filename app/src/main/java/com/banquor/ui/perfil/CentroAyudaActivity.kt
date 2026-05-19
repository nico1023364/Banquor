package com.banquor.ui.perfil

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.perfil.adapters.FAQAdapter
import com.banquor.ui.perfil.model.PreguntaFrecuente

class CentroAyudaActivity : AppCompatActivity() {

    private val preguntas = mutableListOf(
        PreguntaFrecuente(1, "¿Cómo creo una cuenta?",
            "Toca \"Comenzar\" en la pantalla de inicio, completa el formulario de registro con tu email y contraseña, y confirma tu cuenta para empezar."),
        PreguntaFrecuente(2, "¿Cómo agrego un restaurante?",
            "Para agregar un restaurante, ve a la pestaña + (Agregar) en la barra de navegación inferior. Llena el formulario con los datos del lugar, sube algunas fotos y presiona \"Guardar\"."),
        PreguntaFrecuente(3, "¿Cómo escribo una reseña?",
            "Entra al detalle de un restaurante, toca \"Ver Todo\" en la sección Reseñas y luego el botón flotante \"Escribir Reseña\". Selecciona estrellas, escribe tu experiencia y opcionalmente agrega fotos."),
        PreguntaFrecuente(4, "¿Cómo cambio mi contraseña?",
            "Ve a Perfil → Configuración → Cambiar Contraseña. Ingresa tu contraseña actual y la nueva (que cumpla los requisitos)."),
        PreguntaFrecuente(5, "¿Cómo reporto contenido?",
            "En cualquier publicación, toca el botón de 3 puntos (más opciones). Ahí encontrarás la opción \"Reportar\", selecciona el motivo y envía el reporte.")
    )

    private lateinit var adapter: FAQAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_centro_ayuda)

        findViewById<ImageButton>(R.id.btn_atras_ayuda).setOnClickListener { finish() }

        adapter = FAQAdapter()
        val recycler = findViewById<RecyclerView>(R.id.recycler_faq)
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter
        adapter.submitList(preguntas)

        findViewById<EditText>(R.id.et_buscar_ayuda).addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val query = s?.toString()?.trim()?.lowercase() ?: ""
                val filtradas = if (query.isBlank()) preguntas
                else preguntas.filter {
                    it.pregunta.lowercase().contains(query) ||
                            it.respuesta.lowercase().contains(query)
                }
                adapter.submitList(filtradas)
            }
            override fun beforeTextChanged(s: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(s: CharSequence?, p1: Int, p2: Int, p3: Int) {}
        })

        findViewById<LinearLayout>(R.id.btn_soporte_email).setOnClickListener {
            try {
                val intent = Intent(Intent.ACTION_SENDTO).apply {
                    data = Uri.parse("mailto:soporte@banquor.com")
                    putExtra(Intent.EXTRA_SUBJECT, "Solicitud de ayuda")
                }
                startActivity(intent)
            } catch (e: Exception) {
                Toast.makeText(this, "No se encontró app de email", Toast.LENGTH_SHORT).show()
            }
        }

        findViewById<LinearLayout>(R.id.btn_soporte_chat).setOnClickListener {
            Toast.makeText(this, "Abriendo chat de soporte…", Toast.LENGTH_SHORT).show()
        }
    }
}