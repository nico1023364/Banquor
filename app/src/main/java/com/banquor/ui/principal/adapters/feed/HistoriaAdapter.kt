package com.banquor.ui.principal.adapters.feed

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.principal.model.feed.Historia

class HistoriaAdapter(
    private val historias: List<Historia>,
    private val onHistoriaClick: (Historia, Int) -> Unit = { _, _ -> }
) : RecyclerView.Adapter<HistoriaAdapter.HistoriaViewHolder>() {

    inner class HistoriaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imagen: ImageView = itemView.findViewById(R.id.img_historia)
        val nombre: TextView = itemView.findViewById(R.id.tv_nombre_historia)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoriaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_historia, parent, false)
        return HistoriaViewHolder(view)
    }

    override fun getItemCount(): Int = historias.size

    override fun onBindViewHolder(holder: HistoriaViewHolder, position: Int) {
        val historia = historias[position]
        holder.imagen.setImageResource(historia.imagenRes)
        holder.nombre.text = historia.nombre
        holder.itemView.setOnClickListener { onHistoriaClick(historia, position) }
    }
}