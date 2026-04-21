package com.banquor.ui.perfil.adapters

import android.text.Editable
import android.text.InputType
import android.text.TextWatcher
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.perfil.model.CampoEditablePerfil

class CamposEditarPerfilAdapter(
    private val campos: MutableList<CampoEditablePerfil>
) : RecyclerView.Adapter<CamposEditarPerfilAdapter.CampoViewHolder>() {

    inner class CampoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvLabel: TextView = itemView.findViewById(R.id.tv_label_campo)
        val etValor: EditText = itemView.findViewById(R.id.et_valor_campo)
        var watcher: TextWatcher? = null
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CampoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_campo_editar_perfil, parent, false)
        return CampoViewHolder(view)
    }

    override fun getItemCount(): Int = campos.size

    override fun onBindViewHolder(holder: CampoViewHolder, position: Int) {
        val campo = campos[position]

        holder.tvLabel.text = campo.label

        holder.watcher?.let {
            holder.etValor.removeTextChangedListener(it)
        }

        if (holder.etValor.text.toString() != campo.value) {
            holder.etValor.setText(campo.value)
            holder.etValor.setSelection(holder.etValor.text.length)
        }

        holder.etValor.hint = campo.hint

        holder.etValor.inputType = when (campo.key) {
            "sitioWeb" -> InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_URI
            else -> {
                if (campo.multilinea) {
                    InputType.TYPE_CLASS_TEXT or
                            InputType.TYPE_TEXT_FLAG_MULTI_LINE or
                            InputType.TYPE_TEXT_FLAG_CAP_SENTENCES
                } else {
                    InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_CAP_SENTENCES
                }
            }
        }

        holder.etValor.isSingleLine = !campo.multilinea
        holder.etValor.minLines = if (campo.multilinea) 4 else 1
        holder.etValor.maxLines = if (campo.multilinea) 5 else 1
        holder.etValor.gravity = if (campo.multilinea) {
            Gravity.TOP or Gravity.START
        } else {
            Gravity.CENTER_VERTICAL or Gravity.START
        }

        holder.watcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) = Unit

            override fun afterTextChanged(s: Editable?) {
                campo.value = s?.toString().orEmpty()
            }
        }

        holder.etValor.addTextChangedListener(holder.watcher)
    }

    fun obtenerCampos(): List<CampoEditablePerfil> = campos
}