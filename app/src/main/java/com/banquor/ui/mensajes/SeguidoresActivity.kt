package com.banquor.ui.mensajes

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.mensajes.adapters.UsuarioSeguidorAdapter
import com.banquor.ui.mensajes.data.SeguidoresRepository

class SeguidoresActivity : AppCompatActivity() {

    private lateinit var adapter: UsuarioSeguidorAdapter
    private var enSeguidores = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_seguidores)

        // Si nos pasan un argumento podemos abrir directamente en "Siguiendo"
        enSeguidores = intent.getBooleanExtra("en_seguidores", true)

        findViewById<ImageButton>(R.id.btn_volver_seguidores).setOnClickListener { finish() }

        adapter = UsuarioSeguidorAdapter { usuario ->
            SeguidoresRepository.toggleSeguir(usuario.id)
        }
        val recycler = findViewById<RecyclerView>(R.id.recycler_usuarios_seguidores)
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        val tabSeguidores = findViewById<LinearLayout>(R.id.tab_seguidores)
        val tabSiguiendo = findViewById<LinearLayout>(R.id.tab_siguiendo)
        tabSeguidores.setOnClickListener { cambiarTab(true) }
        tabSiguiendo.setOnClickListener { cambiarTab(false) }

        findViewById<EditText>(R.id.et_buscar_seguidores).addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                adapter.submitList(SeguidoresRepository.buscar(s?.toString() ?: "", enSeguidores))
            }
            override fun beforeTextChanged(s: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(s: CharSequence?, p1: Int, p2: Int, p3: Int) {}
        })

        cambiarTab(enSeguidores)
    }

    private fun cambiarTab(seguidores: Boolean) {
        enSeguidores = seguidores

        val tvSeg = findViewById<TextView>(R.id.tv_tab_seguidores)
        val tvSig = findViewById<TextView>(R.id.tv_tab_siguiendo)
        val indSeg = findViewById<View>(R.id.indicator_seguidores)
        val indSig = findViewById<View>(R.id.indicator_siguiendo)
        val tvTotal = findViewById<TextView>(R.id.tv_total_seguidores)
        val tvTitulo = findViewById<TextView>(R.id.tv_titulo_seguidores)

        if (seguidores) {
            tvSeg.setTextColor(getColor(R.color.secondary))
            tvSig.setTextColor(getColor(R.color.cafe))
            indSeg.setBackgroundColor(getColor(R.color.secondary))
            indSig.setBackgroundColor(getColor(android.R.color.transparent))
            tvTitulo.text = getString(R.string.seguidores)
            tvTotal.text = SeguidoresRepository.totalSeguidores().toString()
            adapter.submitList(SeguidoresRepository.obtenerSeguidores())
        } else {
            tvSeg.setTextColor(getColor(R.color.cafe))
            tvSig.setTextColor(getColor(R.color.secondary))
            indSeg.setBackgroundColor(getColor(android.R.color.transparent))
            indSig.setBackgroundColor(getColor(R.color.secondary))
            tvTitulo.text = getString(R.string.siguiendo)
            tvTotal.text = SeguidoresRepository.totalSiguiendo().toString()
            adapter.submitList(SeguidoresRepository.obtenerSiguiendo())
        }

        findViewById<EditText>(R.id.et_buscar_seguidores).text?.clear()
    }
}