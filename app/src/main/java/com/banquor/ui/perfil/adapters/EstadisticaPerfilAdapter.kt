package com.banquor.ui.perfil.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.view.isVisible
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.perfil.model.EstadisticaPerfil

class EstadisticaPerfilAdapter : RecyclerView.Adapter<EstadisticaPerfilAdapter.EstadisticaViewHolder>() {

    private val estadisticas = mutableListOf<EstadisticaPerfil>()

    inner class EstadisticaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvValor: TextView = itemView.findViewById(R.id.tv_valor_estadistica)
        val tvTitulo: TextView = itemView.findViewById(R.id.tv_titulo_estadistica)
        val divider: View = itemView.findViewById(R.id.view_divider_estadistica)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EstadisticaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_estadistica_perfil, parent, false)
        return EstadisticaViewHolder(view)
    }

    override fun getItemCount(): Int = estadisticas.size

    override fun onBindViewHolder(holder: EstadisticaViewHolder, position: Int) {
        val item = estadisticas[position]
        holder.tvValor.text = item.valor
        holder.tvTitulo.text = item.titulo
        holder.divider.visibility = if (position == estadisticas.lastIndex) View.GONE else View.VISIBLE
    }

    fun submitList(nuevaLista: List<EstadisticaPerfil>) {
        estadisticas.clear()
        estadisticas.addAll(nuevaLista)
        notifyDataSetChanged()
    }
}