package com.banquor.ui.mensajes.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.mensajes.model.UsuarioSeguidor

class UsuarioSeguidorAdapter(
    private val onToggleSeguir: (UsuarioSeguidor) -> Unit
) : RecyclerView.Adapter<UsuarioSeguidorAdapter.VH>() {

    private val items = mutableListOf<UsuarioSeguidor>()

    inner class VH(v: View) : RecyclerView.ViewHolder(v) {
        val img: ImageView = v.findViewById(R.id.img_avatar_usuario)
        val tvNombre: TextView = v.findViewById(R.id.tv_nombre_usuario)
        val tvUsername: TextView = v.findViewById(R.id.tv_username_usuario)
        val btnSeguir: TextView = v.findViewById(R.id.btn_seguir_usuario)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH =
        VH(LayoutInflater.from(parent.context).inflate(R.layout.item_usuario_seguidor, parent, false))

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val u = items[position]
        holder.img.setImageResource(u.avatarRes)
        holder.tvNombre.text = u.nombre
        holder.tvUsername.text = u.username
        if (u.siguiendo) {
            holder.btnSeguir.text = "Siguiendo"
            holder.btnSeguir.setBackgroundResource(R.drawable.bg_chip_siguiendo)
            holder.btnSeguir.setTextColor(holder.itemView.context.getColor(R.color.text))
        } else {
            holder.btnSeguir.text = "Seguir"
            holder.btnSeguir.setBackgroundResource(R.drawable.bg_chip_seguir)
            holder.btnSeguir.setTextColor(holder.itemView.context.getColor(R.color.white))
        }
        holder.btnSeguir.setOnClickListener {
            val nuevo = u.copy(siguiendo = !u.siguiendo)
            items[position] = nuevo
            notifyItemChanged(position)
            onToggleSeguir(nuevo)
        }
    }

    fun submitList(nueva: List<UsuarioSeguidor>) {
        items.clear(); items.addAll(nueva); notifyDataSetChanged()
    }
}