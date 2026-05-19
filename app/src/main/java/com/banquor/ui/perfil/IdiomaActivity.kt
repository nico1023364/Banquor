package com.banquor.ui.perfil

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
import com.banquor.ui.perfil.adapters.IdiomaAdapter
import com.banquor.ui.perfil.data.ConfiguracionPrefsRepository
import com.banquor.ui.perfil.model.Idioma

class IdiomaActivity : AppCompatActivity() {

    private val todosLosIdiomas = listOf(
        Idioma("es", "Español", "🇪🇸"),
        Idioma("en", "English", "🇬🇧"),
        Idioma("fr", "Français", "🇫🇷"),
        Idioma("de", "Deutsch", "🇩🇪"),
        Idioma("it", "Italiano", "🇮🇹"),
        Idioma("pt", "Português", "🇧🇷"),
        Idioma("ja", "日本語", "🇯🇵"),
        Idioma("zh", "中文", "🇨🇳")
    )

    private lateinit var adapter: IdiomaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_idioma)

        findViewById<ImageButton>(R.id.btn_atras_idioma).setOnClickListener { finish() }

        adapter = IdiomaAdapter { idioma ->
            ConfiguracionPrefsRepository.codigoIdioma = idioma.codigo
            Toast.makeText(this,
                getString(R.string.idioma_cambiado, idioma.nombre),
                Toast.LENGTH_SHORT).show()
            finish()
        }

        val recycler = findViewById<RecyclerView>(R.id.recycler_idiomas)
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter
        adapter.submitList(todosLosIdiomas, ConfiguracionPrefsRepository.codigoIdioma)

        findViewById<EditText>(R.id.et_buscar_idioma).addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val query = s?.toString()?.trim()?.lowercase() ?: ""
                val filtrados = if (query.isBlank()) todosLosIdiomas
                else todosLosIdiomas.filter { it.nombre.lowercase().contains(query) }
                adapter.submitList(filtrados, ConfiguracionPrefsRepository.codigoIdioma)
            }
            override fun beforeTextChanged(s: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(s: CharSequence?, p1: Int, p2: Int, p3: Int) {}
        })
    }
}