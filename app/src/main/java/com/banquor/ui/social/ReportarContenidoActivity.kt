package com.banquor.ui.social

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.banquor.R

class ReportarContenidoActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_TIPO = "extra_tipo"               // "publicacion", "resena", "usuario"
        const val EXTRA_REFERENCIA_ID = "extra_ref_id"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reportar_contenido)

        // No usamos los extras directamente en la UI, pero los recibimos para
        // referenciar qué se está reportando (luego se manda a backend/Supabase)
        val tipo = intent.getStringExtra(EXTRA_TIPO) ?: "publicacion"
        val refId = intent.getIntExtra(EXTRA_REFERENCIA_ID, 0)

        findViewById<ImageButton>(R.id.btn_atras_reportar).setOnClickListener { finish() }

        findViewById<Button>(R.id.btn_enviar_reporte).setOnClickListener {
            val radioGroup = findViewById<RadioGroup>(R.id.radio_group_motivos)
            val motivoId = radioGroup.checkedRadioButtonId
            if (motivoId == -1) {
                Toast.makeText(this, getString(R.string.error_seleccionar_motivo), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val motivo = when (motivoId) {
                R.id.radio_inapropiado -> getString(R.string.motivo_inapropiado)
                R.id.radio_falso -> getString(R.string.motivo_falso)
                R.id.radio_spam -> getString(R.string.motivo_spam)
                R.id.radio_acoso -> getString(R.string.motivo_acoso)
                R.id.radio_suplantacion -> getString(R.string.motivo_suplantacion)
                else -> getString(R.string.motivo_otro)
            }
            val descripcion = findViewById<EditText>(R.id.et_descripcion_reporte).text.toString().trim()

            // En el futuro: ReporteRepository.crearReporte(tipo, refId, motivo, descripcion)
            // Por ahora solo registramos y mostramos toast
            android.util.Log.d("Banquor", "Reporte: tipo=$tipo refId=$refId motivo=$motivo desc=$descripcion")

            Toast.makeText(this, getString(R.string.reporte_enviado), Toast.LENGTH_LONG).show()
            finish()
        }
    }
}