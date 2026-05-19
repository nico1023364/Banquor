package com.banquor.ui.perfil

import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat
import com.banquor.R
import com.banquor.ui.perfil.data.ConfiguracionPrefsRepository

class NotificacionesAjustesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notificaciones_ajustes)

        findViewById<ImageButton>(R.id.btn_atras_notif).setOnClickListener { finish() }

        val prefs = ConfiguracionPrefsRepository

        configurarFila(
            R.id.row_actividad_social,
            getString(R.string.actividad_social),
            getString(R.string.actividad_social_desc),
            prefs.actividadSocial
        ) { prefs.actividadSocial = it }

        configurarFila(
            R.id.row_nuevos_seguidores,
            getString(R.string.nuevos_seguidores),
            null,
            prefs.nuevosSeguidores
        ) { prefs.nuevosSeguidores = it }

        configurarFila(
            R.id.row_mensajes_directos,
            getString(R.string.mensajes_directos),
            null,
            prefs.mensajesDirectos
        ) { prefs.mensajesDirectos = it }

        configurarFila(
            R.id.row_nuevos_rest_cerca,
            getString(R.string.nuevos_restaurantes_cerca),
            null,
            prefs.nuevosRestaurantesCerca
        ) { prefs.nuevosRestaurantesCerca = it }

        configurarFila(
            R.id.row_ofertas,
            getString(R.string.ofertas_promociones),
            null,
            prefs.ofertasPromociones
        ) { prefs.ofertasPromociones = it }

        configurarFila(
            R.id.row_act_favoritos,
            getString(R.string.actualizaciones_favoritos),
            null,
            prefs.actualizacionesFavoritos
        ) { prefs.actualizacionesFavoritos = it }

        configurarFila(
            R.id.row_respuestas_resenas,
            getString(R.string.respuestas_resenas),
            null,
            prefs.respuestasResenas
        ) { prefs.respuestasResenas = it }

        configurarFila(
            R.id.row_resenas_amigos,
            getString(R.string.resenas_amigos),
            null,
            prefs.resenasAmigos
        ) { prefs.resenasAmigos = it }
    }

    private fun configurarFila(
        rowId: Int,
        label: String,
        subtitulo: String?,
        valorInicial: Boolean,
        onChange: (Boolean) -> Unit
    ) {
        val row = findViewById<View>(rowId)
        row.findViewById<TextView>(R.id.tv_label_switch).text = label

        val tvSub = row.findViewById<TextView>(R.id.tv_subtitulo_switch)
        if (subtitulo != null) {
            tvSub.text = subtitulo
            tvSub.visibility = View.VISIBLE
        } else {
            tvSub.visibility = View.GONE
        }

        val switch = row.findViewById<SwitchCompat>(R.id.switch_pref)
        switch.isChecked = valorInicial
        switch.setOnCheckedChangeListener { _, isChecked -> onChange(isChecked) }
    }
}