package com.banquor.ui.social.adapters

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.restaurantes.model.Restaurante

class RestauranteSeleccionableAdapter(
    private val onToggle: (Restaurante) -> Unit
) : RecyclerView.Adapter<RestauranteSeleccionableAdapter.VH>() {

    private val items = mutableListOf<Restaurante>()
    private val seleccionados = mutableSetOf<Int>()

    inner class VH(v: View) : RecyclerView.ViewHolder(v) {
        val img: ImageView = v.findViewById(R.id.img_restaurante_select)
        val tvNombre: TextView = v.findViewById(R.id.tv_nombre_restaurante_select)
        val tvSubtitulo: TextView = v.findViewById(R.id.tv_subtitulo_restaurante_select)
        val imgCheck: ImageView = v.findViewById(R.id.img_check_seleccion)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH =
        VH(LayoutInflater.from(parent.context).inflate(R.layout.item_restaurante_seleccionable, parent, false))

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val r = items[position]
        holder.tvNombre.text = r.nombre
        holder.tvSubtitulo.text = r.cocina

        when {
            !r.imagenPortadaUri.isNullOrBlank() -> {
                try { holder.img.setImageURI(Uri.parse(r.imagenPortadaUri)) }
                catch (_: Exception) { holder.img.setImageResource(R.drawable.post_pizza) }
            }
            r.imagenPortadaRes != 0 -> holder.img.setImageResource(r.imagenPortadaRes)
            else -> holder.img.setImageResource(R.drawable.post_pizza)
        }

        val seleccionado = seleccionados.contains(r.id)
        holder.imgCheck.setImageResource(
            if (seleccionado) R.drawable.ic_check_circle_secondary else R.drawable.ic_plus_circle
        )

        holder.itemView.setOnClickListener {
            if (seleccionados.contains(r.id)) seleccionados.remove(r.id)
            else seleccionados.add(r.id)
            notifyItemChanged(holder.adapterPosition)
            onToggle(r)
        }
    }

    fun submitList(nuevaLista: List<Restaurante>) {
        items.clear(); items.addAll(nuevaLista); notifyDataSetChanged()
    }

    fun obtenerSeleccionados(): List<Int> = seleccionados.toList()
}