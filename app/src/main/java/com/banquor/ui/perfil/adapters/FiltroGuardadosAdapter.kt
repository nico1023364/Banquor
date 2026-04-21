package com.banquor.ui.perfil.adapters

import android.graphics.Typeface
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.perfil.model.FiltroGuardado

class FiltroGuardadosAdapter(
    private val onFiltroClick: (FiltroGuardado) -> Unit
) : RecyclerView.Adapter<FiltroGuardadosAdapter.FiltroViewHolder>() {

    private val filtros = mutableListOf<FiltroGuardado>()

    inner class FiltroViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNombre: TextView = itemView.findViewById(R.id.tv_nombre_filtro_guardado)
        val indicador: View = itemView.findViewById(R.id.view_indicador_filtro_guardado)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FiltroViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_filtro_guardado, parent, false)
        return FiltroViewHolder(view)
    }

    override fun getItemCount(): Int = filtros.size

    override fun onBindViewHolder(holder: FiltroViewHolder, position: Int) {
        val item = filtros[position]
        val context = holder.itemView.context

        holder.tvNombre.text = item.nombre
        holder.indicador.visibility = if (item.seleccionado) View.VISIBLE else View.INVISIBLE

        holder.tvNombre.setTextColor(
            if (item.seleccionado) {
                ContextCompat.getColor(context, R.color.secondary)
            } else {
                ContextCompat.getColor(context, R.color.text)
            }
        )


        holder.tvNombre.setTypeface(
            holder.tvNombre.typeface,
            if (item.seleccionado) Typeface.BOLD else Typeface.NORMAL
        )

        holder.itemView.setOnClickListener {
            filtros.forEach { it.seleccionado = false }
            item.seleccionado = true
            notifyDataSetChanged()
            onFiltroClick(item)
        }
    }

    fun submitList(nuevaLista: List<FiltroGuardado>) {
        filtros.clear()
        filtros.addAll(nuevaLista)
        notifyDataSetChanged()
    }
}