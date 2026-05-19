package com.banquor.ui.mensajes

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.mensajes.adapters.ConversacionAdapter
import com.banquor.ui.mensajes.data.MensajeRepository

class BandejaMensajesActivity : AppCompatActivity() {

    private lateinit var adapter: ConversacionAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bandeja_mensajes)

        adapter = ConversacionAdapter { conv ->
            val intent = Intent(this, ChatActivity::class.java)
            intent.putExtra("conversacion_id", conv.id)
            startActivity(intent)
        }

        val recycler = findViewById<RecyclerView>(R.id.recycler_conversaciones)
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter
        adapter.submitList(MensajeRepository.obtenerConversaciones())

        findViewById<EditText>(R.id.et_buscar_conversacion).addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                adapter.submitList(MensajeRepository.buscarConversaciones(s?.toString() ?: ""))
            }
            override fun beforeTextChanged(s: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(s: CharSequence?, p1: Int, p2: Int, p3: Int) {}
        })

        findViewById<ImageButton>(R.id.btn_nuevo_mensaje).setOnClickListener {
            Toast.makeText(this, "Nuevo mensaje (próximamente)", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onResume() {
        super.onResume()
        adapter.submitList(MensajeRepository.obtenerConversaciones())
    }
}