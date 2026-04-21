package com.banquor.ui.perfil.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.perfil.model.EstadoGuardado
import com.banquor.ui.perfil.model.Guardado

class GuardadosAdapter : RecyclerView.Adapter<GuardadosAdapter.GuardadoViewHolder>() {

    private val guardados = mutableListOf<Guardado>()

    inner class GuardadoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvEstado: TextView = itemView.findViewById(R.id.tv_estado_guardado)
        val tvNombre: TextView = itemView.findViewById(R.id.tv_nombre_guardado)
        val tvCategoria: TextView = itemView.findViewById(R.id.tv_categoria_guardado)
        val tvRating: TextView = itemView.findViewById(R.id.tv_rating_guardado)
        val imgBookmark: ImageView = itemView.findViewById(R.id.img_bookmark_guardado)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GuardadoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_guardado, parent, false)
        return GuardadoViewHolder(view)
    }

    override fun getItemCount(): Int = guardados.size

    override fun onBindViewHolder(holder: GuardadoViewHolder, position: Int) {
        val item = guardados[position]

        holder.tvNombre.text = item.nombre
        holder.tvCategoria.text = item.categoria
        holder.tvRating.text = item.rating

        when (item.estado) {
            EstadoGuardado.VISITADO -> {
                holder.tvEstado.text = "Visitado"
                holder.tvEstado.setBackgroundResource(R.drawable.bg_estado_visitado)
                holder.tvEstado.setTextColor(
                    ContextCompat.getColor(holder.itemView.context, R.color.white)
                )
            }

            EstadoGuardado.PENDIENTE -> {
                holder.tvEstado.text = "Pendiente"
                holder.tvEstado.setBackgroundResource(R.drawable.bg_estado_pendiente)
                holder.tvEstado.setTextColor(
                    ContextCompat.getColor(holder.itemView.context, R.color.text)
                )
            }
        }

        holder.imgBookmark.setImageResource(R.drawable.ic_bookmark_saved)
    }

    fun submitList(nuevaLista: List<Guardado>) {
        guardados.clear()
        guardados.addAll(nuevaLista)
        notifyDataSetChanged()
    }
}