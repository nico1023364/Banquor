package com.banquor.ui.restaurantes.adapters

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.restaurantes.model.Restaurante

class RestauranteListAdapter(
    private val onClick: (Restaurante) -> Unit
) : RecyclerView.Adapter<RestauranteListAdapter.RestauranteVH>() {

    private val restaurantes = mutableListOf<Restaurante>()

    inner class RestauranteVH(v: View) : RecyclerView.ViewHolder(v) {
        val img: ImageView = v.findViewById(R.id.img_restaurante_lista)
        val tvNombre: TextView = v.findViewById(R.id.tv_nombre_restaurante_lista)
        val tvSubtitulo: TextView = v.findViewById(R.id.tv_subtitulo_restaurante_lista)
        val tvRating: TextView = v.findViewById(R.id.tv_rating_restaurante_lista)
        val tvDistancia: TextView = v.findViewById(R.id.tv_distancia_restaurante_lista)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RestauranteVH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_restaurante_lista, parent, false)
        return RestauranteVH(view)
    }

    override fun getItemCount(): Int = restaurantes.size

    override fun onBindViewHolder(holder: RestauranteVH, position: Int) {
        val r = restaurantes[position]
        holder.tvNombre.text = r.nombre
        holder.tvSubtitulo.text = r.subtitulo
        holder.tvRating.text =
            if (r.rating > 0) r.rating.toString()
            else holder.itemView.context.getString(R.string.sin_calificacion_corto)
        holder.tvDistancia.text = r.distancia.ifBlank { "—" }

        // Imagen: URI > resource > fallback
        when {
            !r.imagenPortadaUri.isNullOrBlank() -> {
                try { holder.img.setImageURI(Uri.parse(r.imagenPortadaUri)) }
                catch (_: Exception) { holder.img.setImageResource(R.drawable.post_pizza) }
            }
            r.imagenPortadaRes != 0 -> holder.img.setImageResource(r.imagenPortadaRes)
            else -> holder.img.setImageResource(R.drawable.post_pizza)
        }

        holder.itemView.setOnClickListener { onClick(r) }
    }

    fun submitList(nuevaLista: List<Restaurante>) {
        restaurantes.clear()
        restaurantes.addAll(nuevaLista)
        notifyDataSetChanged()
    }
}