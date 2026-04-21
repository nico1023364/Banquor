package com.banquor.ui.perfil.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.perfil.model.PublicacionPerfil

class PublicacionPerfilAdapter : RecyclerView.Adapter<PublicacionPerfilAdapter.PublicacionPerfilViewHolder>() {

    private val publicaciones = mutableListOf<PublicacionPerfil>()

    inner class PublicacionPerfilViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imagen: ImageView = itemView.findViewById(R.id.img_publicacion_perfil)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PublicacionPerfilViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_publicacion_perfil, parent, false)
        return PublicacionPerfilViewHolder(view)
    }

    override fun getItemCount(): Int = publicaciones.size

    override fun onBindViewHolder(holder: PublicacionPerfilViewHolder, position: Int) {
        val publicacion = publicaciones[position]
        holder.imagen.setImageResource(publicacion.imagenRes)
    }

    fun submitList(nuevaLista: List<PublicacionPerfil>) {
        publicaciones.clear()
        publicaciones.addAll(nuevaLista)
        notifyDataSetChanged()
    }
}