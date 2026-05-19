package com.banquor.ui.mensajes

import android.os.Bundle
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.mensajes.adapters.MensajeAdapter
import com.banquor.ui.mensajes.data.MensajeRepository

class ChatActivity : AppCompatActivity() {

    private lateinit var adapter: MensajeAdapter
    private var conversacionId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chat)

        conversacionId = intent.getIntExtra("conversacion_id", 1)
        val conversacion = MensajeRepository.obtenerConversacionPorId(conversacionId)

        findViewById<TextView>(R.id.tv_nombre_chat).text = conversacion?.nombreUsuario ?: ""

        findViewById<ImageButton>(R.id.btn_volver_chat).setOnClickListener { finish() }

        adapter = MensajeAdapter()
        val recycler = findViewById<RecyclerView>(R.id.recycler_mensajes)
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter
        adapter.submitList(MensajeRepository.obtenerMensajes(conversacionId))
        recycler.scrollToPosition(adapter.itemCount - 1)

        val etMensaje = findViewById<EditText>(R.id.et_mensaje)
        findViewById<ImageButton>(R.id.btn_enviar_mensaje).setOnClickListener {
            val texto = etMensaje.text.toString().trim()
            if (texto.isNotEmpty()) {
                val nuevo = MensajeRepository.enviarMensaje(conversacionId, texto)
                adapter.agregarMensaje(nuevo)
                etMensaje.text.clear()
                recycler.scrollToPosition(adapter.itemCount - 1)
            }
        }
    }
}