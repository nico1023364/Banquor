package com.banquor.ui.social

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.banquor.R
import com.banquor.ui.restaurantes.DetalleRestauranteActivity
import com.banquor.ui.social.data.HistoriaRepository

class VerHistoriaActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_HISTORIA_ID = "extra_historia_id"
        private const val DURACION_HISTORIA_MS = 7000L
    }

    private var idActual: Int = 1
    private val handler = Handler(Looper.getMainLooper())
    private val progressRunnable = object : Runnable {
        var startTime = 0L
        override fun run() {
            val elapsed = System.currentTimeMillis() - startTime
            val progreso = ((elapsed.toFloat() / DURACION_HISTORIA_MS) * 100).toInt()
            findViewById<ProgressBar>(R.id.pb_historia).progress = progreso.coerceAtMost(100)
            if (progreso >= 100) {
                finish()
            } else {
                handler.postDelayed(this, 50)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ver_historia)

        idActual = intent.getIntExtra(EXTRA_HISTORIA_ID, 1)
        cargarHistoria(idActual)

        findViewById<ImageButton>(R.id.btn_cerrar_historia).setOnClickListener { finish() }

        // Tap derecho → siguiente | Tap izquierdo → anterior (o cerrar)
        findViewById<View>(R.id.tap_next).setOnClickListener {
            cambiarHistoria(siguiente = true)
        }
        findViewById<View>(R.id.tap_prev).setOnClickListener {
            cambiarHistoria(siguiente = false)
        }

        // Tap en tag → abre detalle restaurante
        findViewById<LinearLayout>(R.id.tag_restaurante_historia).setOnClickListener {
            val historia = HistoriaRepository.obtenerHistoria(idActual) ?: return@setOnClickListener
            val intent = Intent(this, DetalleRestauranteActivity::class.java).apply {
                putExtra(DetalleRestauranteActivity.EXTRA_RESTAURANTE_ID, historia.restauranteId)
            }
            startActivity(intent)
        }

        // Enviar respuesta
        findViewById<ImageButton>(R.id.btn_enviar_respuesta_historia).setOnClickListener {
            val et = findViewById<EditText>(R.id.et_responder_historia)
            val texto = et.text.toString().trim()
            if (texto.isNotBlank()) {
                Toast.makeText(this, "Respuesta enviada", Toast.LENGTH_SHORT).show()
                et.setText("")
            }
        }
    }

    private fun cargarHistoria(id: Int) {
        val historia = HistoriaRepository.obtenerHistoria(id) ?: run { finish(); return }
        idActual = id
        findViewById<ImageView>(R.id.img_historia_completa).setImageResource(historia.imagenRes)
        findViewById<ImageView>(R.id.img_avatar_historia).setImageResource(historia.avatarRes)
        findViewById<TextView>(R.id.tv_usuario_historia).text = historia.usuario
        findViewById<TextView>(R.id.tv_tiempo_historia).text = historia.tiempo
        findViewById<TextView>(R.id.tv_nombre_restaurante_historia).text = historia.restauranteNombre
        findViewById<TextView>(R.id.tv_rating_restaurante_historia).text = historia.restauranteRating.toString()
        findViewById<EditText>(R.id.et_responder_historia).hint =
            "Responder a ${historia.usuario.split(" ").first()}…"

        // Reiniciar timer
        handler.removeCallbacks(progressRunnable)
        findViewById<ProgressBar>(R.id.pb_historia).progress = 0
        progressRunnable.startTime = System.currentTimeMillis()
        handler.post(progressRunnable)
    }

    private fun cambiarHistoria(siguiente: Boolean) {
        val todas = HistoriaRepository.obtenerTodas()
        val idx = todas.indexOfFirst { it.id == idActual }
        val nuevoIdx = if (siguiente) idx + 1 else idx - 1
        if (nuevoIdx in todas.indices) {
            cargarHistoria(todas[nuevoIdx].id)
        } else {
            finish()
        }
    }

    override fun onPause() {
        super.onPause()
        handler.removeCallbacks(progressRunnable)
    }

    override fun onResume() {
        super.onResume()
        if (!isFinishing) {
            progressRunnable.startTime = System.currentTimeMillis()
            handler.post(progressRunnable)
        }
    }
}