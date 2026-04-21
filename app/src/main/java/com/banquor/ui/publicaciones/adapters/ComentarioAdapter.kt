package com.banquor.ui.publicaciones.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.publicaciones.model.Comentario

class ComentarioAdapter : RecyclerView.Adapter<ComentarioAdapter.ComentarioViewHolder>() {

    private val comentarios = mutableListOf<Comentario>()

    inner class ComentarioViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgAvatar: ImageView = itemView.findViewById(R.id.img_avatar_comentario)
        val tvUsuario: TextView = itemView.findViewById(R.id.tv_usuario_comentario)
        val tvTiempo: TextView = itemView.findViewById(R.id.tv_tiempo_comentario)
        val tvTexto: TextView = itemView.findViewById(R.id.tv_texto_comentario)
        val tvLikes: TextView = itemView.findViewById(R.id.tv_likes_comentario)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ComentarioViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_comentario, parent, false)
        return ComentarioViewHolder(view)
    }

    override fun getItemCount(): Int = comentarios.size

    override fun onBindViewHolder(holder: ComentarioViewHolder, position: Int) {
        val item = comentarios[position]
        holder.imgAvatar.setImageResource(item.avatarRes)
        holder.tvUsuario.text = item.usuario
        holder.tvTiempo.text = item.tiempo
        holder.tvTexto.text = item.texto
        holder.tvLikes.text = item.likes.toString()
    }

    fun submitList(nuevaLista: List<Comentario>) {
        comentarios.clear()
        comentarios.addAll(nuevaLista)
        notifyDataSetChanged()
    }
}