package com.banquor.ui.principal.adapters.busqueda

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.restaurantes.model.Restaurante

class ResultadoBusquedaAdapter(
    private val onClick: (Restaurante) -> Unit
) : RecyclerView.Adapter<ResultadoBusquedaAdapter.VH>() {

    private val items = mutableListOf<Restaurante>()

    inner class VH(v: View) : RecyclerView.ViewHolder(v) {
        val img: ImageView = v.findViewById(R.id.img_resultado)
        val badge: TextView = v.findViewById(R.id.badge_estado)
        val tvNombre: TextView = v.findViewById(R.id.tv_nombre_resultado)
        val tvSubtitulo: TextView = v.findViewById(R.id.tv_subtitulo_resultado)
        val tvRating: TextView = v.findViewById(R.id.tv_rating_resultado)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH =
        VH(LayoutInflater.from(parent.context).inflate(R.layout.item_restaurante_resultado, parent, false))

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val r = items[position]
        val ctx = holder.itemView.context

        holder.tvNombre.text = r.nombre
        holder.tvSubtitulo.text = "${r.cocina} · ${r.rangoPrecio} · ${r.distancia}"
        holder.tvRating.text = if (r.rating > 0) r.rating.toString() else "—"

        // Badge ABIERTO/CERRADO
        if (r.abierto) {
            holder.badge.setBackgroundResource(R.drawable.bg_badge_abierto)
            holder.badge.text = ctx.getString(R.string.abierto)
            holder.badge.setTextColor(ContextCompat.getColor(ctx, R.color.secondary))
        } else {
            holder.badge.setBackgroundResource(R.drawable.bg_badge_cerrado)
            holder.badge.text = ctx.getString(R.string.cerrado)
            holder.badge.setTextColor(ContextCompat.getColor(ctx, R.color.cafe))
        }

        // Imagen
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

    fun submitList(lista: List<Restaurante>) {
        items.clear(); items.addAll(lista); notifyDataSetChanged()
    }
}