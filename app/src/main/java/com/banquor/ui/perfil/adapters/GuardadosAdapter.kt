package com.banquor.ui.perfil.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.perfil.model.EstadoGuardado
import com.banquor.ui.perfil.model.Guardado

class GuardadosAdapter(
    private val onClick: (Guardado) -> Unit = {},
    private val onBookmarkClick: (Guardado) -> Unit = {}
) : RecyclerView.Adapter<GuardadosAdapter.VH>() {

    private val items = mutableListOf<Guardado>()

    inner class VH(v: View) : RecyclerView.ViewHolder(v) {
        val imgFondo: ImageView = v.findViewById(R.id.img_fondo_guardado)
        val tvEstado: TextView = v.findViewById(R.id.tv_estado_guardado)
        val tvNombre: TextView = v.findViewById(R.id.tv_nombre_guardado)
        val tvCategoria: TextView = v.findViewById(R.id.tv_categoria_guardado)
        val tvRating: TextView = v.findViewById(R.id.tv_rating_texto_guardado)
        val rating: LinearLayout = v.findViewById(R.id.tv_rating_guardado)
        val imgBookmark: ImageView = v.findViewById(R.id.img_bookmark_guardado)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH =
        VH(LayoutInflater.from(parent.context).inflate(R.layout.item_guardado, parent, false))

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val g = items[position]
        val ctx = holder.itemView.context

        if (g.imagenRes != 0) holder.imgFondo.setImageResource(g.imagenRes)
        else holder.imgFondo.setImageResource(R.drawable.post_pizza)

        holder.tvNombre.text = g.nombre
        holder.tvCategoria.text = g.categoria

        // Rating: ocultar si no hay
        if (g.rating == "—" || g.rating.isBlank()) {
            holder.rating.visibility = View.GONE
        } else {
            holder.rating.visibility = View.VISIBLE
            holder.tvRating.text = g.rating
        }

        // Estado: visitado / pendiente
        if (g.estado == EstadoGuardado.VISITADO) {
            holder.tvEstado.text = "Visitado"
            holder.tvEstado.setBackgroundResource(R.drawable.bg_estado_visitado)
            holder.tvEstado.setTextColor(ContextCompat.getColor(ctx, R.color.white))
        } else {
            holder.tvEstado.text = "Pendiente"
            holder.tvEstado.setBackgroundResource(R.drawable.bg_estado_pendiente)
            holder.tvEstado.setTextColor(ContextCompat.getColor(ctx, R.color.white))
        }

        holder.itemView.setOnClickListener { onClick(g) }
        holder.imgBookmark.setOnClickListener { onBookmarkClick(g) }
    }

    fun submitList(nuevaLista: List<Guardado>) {
        items.clear(); items.addAll(nuevaLista); notifyDataSetChanged()
    }
}