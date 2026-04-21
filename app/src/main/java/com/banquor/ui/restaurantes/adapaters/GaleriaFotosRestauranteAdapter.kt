package com.banquor.ui.restaurantes.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.restaurantes.model.FotoRestaurante

class GaleriaFotosRestauranteAdapter :
    RecyclerView.Adapter<GaleriaFotosRestauranteAdapter.FotoViewHolder>() {

    private val fotos = mutableListOf<FotoRestaurante>()

    inner class FotoViewHolder(itemView: android.view.View) : RecyclerView.ViewHolder(itemView) {
        val imgFoto: ImageView = itemView.findViewById(R.id.img_foto_restaurante)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FotoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_foto_restaurante, parent, false)
        return FotoViewHolder(view)
    }

    override fun getItemCount(): Int = fotos.size

    override fun onBindViewHolder(holder: FotoViewHolder, position: Int) {
        holder.imgFoto.setImageResource(fotos[position].imagenRes)
    }

    fun submitList(nuevaLista: List<FotoRestaurante>) {
        fotos.clear()
        fotos.addAll(nuevaLista)
        notifyDataSetChanged()
    }
}