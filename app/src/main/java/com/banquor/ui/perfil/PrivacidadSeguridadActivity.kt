package com.banquor.ui.perfil

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat
import com.banquor.R
import com.banquor.ui.perfil.data.ConfiguracionPrefsRepository

class PrivacidadSeguridadActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_privacidad_seguridad)

        findViewById<ImageButton>(R.id.btn_atras_priv).setOnClickListener { finish() }

        val prefs = ConfiguracionPrefsRepository

        configurarFila(R.id.row_cuenta_privada,
            getString(R.string.cuenta_privada),
            getString(R.string.cuenta_privada_desc),
            prefs.cuentaPrivada) { prefs.cuentaPrivada = it }

        configurarFila(R.id.row_estado_linea,
            getString(R.string.mostrar_estado_linea),
            null, prefs.mostrarEstadoLinea) { prefs.mostrarEstadoLinea = it }

        configurarFila(R.id.row_rest_visitados,
            getString(R.string.mostrar_restaurantes_visitados),
            null, prefs.mostrarRestaurantesVisitados) { prefs.mostrarRestaurantesVisitados = it }

        configurarFila(R.id.row_compartir_ubic,
            getString(R.string.compartir_ubicacion),
            null, prefs.compartirUbicacion) { prefs.compartirUbicacion = it }

        configurarFila(R.id.row_dos_factores,
            getString(R.string.autenticacion_dos_factores),
            null, prefs.autenticacionDosFactores) { activado ->
            prefs.autenticacionDosFactores = activado
            if (activado) Toast.makeText(this, getString(R.string.dos_factores_activo), Toast.LENGTH_SHORT).show()
        }

        findViewById<LinearLayout>(R.id.row_sesiones_activas).setOnClickListener {
            Toast.makeText(this, "Dispositivos: Pixel 7 (este), iPhone 14", Toast.LENGTH_LONG).show()
        }

        findViewById<Button>(R.id.btn_descargar_datos).setOnClickListener {
            Toast.makeText(this, getString(R.string.datos_solicitados), Toast.LENGTH_LONG).show()
        }
    }

    private fun configurarFila(
        rowId: Int, label: String, subtitulo: String?,
        valorInicial: Boolean, onChange: (Boolean) -> Unit
    ) {
        val row = findViewById<View>(rowId)
        row.findViewById<TextView>(R.id.tv_label_switch).text = label
        val tvSub = row.findViewById<TextView>(R.id.tv_subtitulo_switch)
        if (subtitulo != null) {
            tvSub.text = subtitulo
            tvSub.visibility = View.VISIBLE
        } else tvSub.visibility = View.GONE
        val switch = row.findViewById<SwitchCompat>(R.id.switch_pref)
        switch.isChecked = valorInicial
        switch.setOnCheckedChangeListener { _, isChecked -> onChange(isChecked) }
    }
}