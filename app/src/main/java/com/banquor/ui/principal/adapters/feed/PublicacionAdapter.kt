package com.banquor.ui.principal.adapters.feed

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.principal.model.feed.Publicacion

class PublicacionAdapter(
    private val publicaciones: List<Publicacion>,
    private val onPublicacionClick: (Int) -> Unit
) : RecyclerView.Adapter<PublicacionAdapter.PublicacionViewHolder>() {

    inner class PublicacionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgAvatar: ImageView = itemView.findViewById(R.id.img_avatar)
        val tvUsuario: TextView = itemView.findViewById(R.id.tv_usuario)
        val tvRestaurante: TextView = itemView.findViewById(R.id.tv_restaurante)
        val tvTiempo: TextView = itemView.findViewById(R.id.tv_tiempo)
        val imgPublicacion: ImageView = itemView.findViewById(R.id.img_publicacion)
        val tvRating: TextView = itemView.findViewById(R.id.tv_rating)
        val tvLikes: TextView = itemView.findViewById(R.id.tv_likes)
        val tvComentarios: TextView = itemView.findViewById(R.id.tv_comentarios)
        val tvDescripcion: TextView = itemView.findViewById(R.id.tv_descripcion)
        val btnVer: View = itemView.findViewById(R.id.btn_ver)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PublicacionViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_publicacion, parent, false)
        return PublicacionViewHolder(view)
    }

    override fun getItemCount(): Int = publicaciones.size

    override fun onBindViewHolder(holder: PublicacionViewHolder, position: Int) {
        val publicacion = publicaciones[position]

        holder.imgAvatar.setImageResource(publicacion.avatarRes)
        holder.tvUsuario.text = publicacion.usuario
        holder.tvRestaurante.text = publicacion.restaurante
        holder.tvTiempo.text = publicacion.tiempo
        holder.imgPublicacion.setImageResource(publicacion.imagenRes)
        holder.tvRating.text = publicacion.rating
        holder.tvLikes.text = publicacion.likes.toString()
        holder.tvComentarios.text = publicacion.comentarios.toString()
        holder.tvDescripcion.text = publicacion.descripcion

        holder.btnVer.setOnClickListener {
            onPublicacionClick(publicacion.id)
        }

        holder.imgPublicacion.setOnClickListener {
            onPublicacionClick(publicacion.id)
        }
    }
}