package com.banquor.ui.mensajes.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.mensajes.model.Conversacion

class ConversacionAdapter(
    private val onClick: (Conversacion) -> Unit
) : RecyclerView.Adapter<ConversacionAdapter.VH>() {

    private val items = mutableListOf<Conversacion>()

    inner class VH(v: View) : RecyclerView.ViewHolder(v) {
        val img: ImageView = v.findViewById(R.id.img_avatar_conversacion)
        val tvNombre: TextView = v.findViewById(R.id.tv_nombre_conversacion)
        val tvUltimo: TextView = v.findViewById(R.id.tv_ultimo_mensaje)
        val tvTiempo: TextView = v.findViewById(R.id.tv_tiempo_conversacion)
        val dot: View = v.findViewById(R.id.dot_no_leido)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH =
        VH(LayoutInflater.from(parent.context).inflate(R.layout.item_conversacion, parent, false))

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val c = items[position]
        holder.img.setImageResource(c.avatarRes)
        holder.tvNombre.text = c.nombreUsuario
        holder.tvUltimo.text = c.ultimoMensaje
        holder.tvTiempo.text = c.tiempo
        holder.dot.visibility = if (c.noLeido) View.VISIBLE else View.INVISIBLE
        holder.itemView.setOnClickListener { onClick(c) }
    }

    fun submitList(nueva: List<Conversacion>) {
        items.clear(); items.addAll(nueva); notifyDataSetChanged()
    }
}