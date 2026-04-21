package com.banquor.ui.restaurantes.adapters

import android.graphics.Typeface
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.restaurantes.model.CategoriaFiltro

class CategoriaRestauranteAdapter(
    private val onCategoriaClick: (CategoriaFiltro) -> Unit
) : RecyclerView.Adapter<CategoriaRestauranteAdapter.CategoriaViewHolder>() {

    private val categorias = mutableListOf<CategoriaFiltro>()

    inner class CategoriaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNombre: TextView = itemView.findViewById(R.id.tv_nombre_categoria)
        val indicador: View = itemView.findViewById(R.id.view_indicador_categoria)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoriaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_categoria_restaurante, parent, false)
        return CategoriaViewHolder(view)
    }

    override fun getItemCount(): Int = categorias.size

    override fun onBindViewHolder(holder: CategoriaViewHolder, position: Int) {
        val item = categorias[position]
        val context = holder.itemView.context

        holder.tvNombre.text = item.nombre
        holder.indicador.visibility = if (item.seleccionada) View.VISIBLE else View.INVISIBLE

        holder.tvNombre.setTextColor(
            if (item.seleccionada) {
                ContextCompat.getColor(context, R.color.secondary)
            } else {
                ContextCompat.getColor(context, R.color.text)
            }
        )

        holder.tvNombre.setTypeface(
            holder.tvNombre.typeface,
            if (item.seleccionada) Typeface.BOLD else Typeface.NORMAL
        )

        holder.itemView.setOnClickListener {
            categorias.forEach { it.seleccionada = false }
            item.seleccionada = true
            notifyDataSetChanged()
            onCategoriaClick(item)
        }
    }

    fun submitList(nuevaLista: List<CategoriaFiltro>) {
        categorias.clear()
        categorias.addAll(nuevaLista)
        notifyDataSetChanged()
    }
}