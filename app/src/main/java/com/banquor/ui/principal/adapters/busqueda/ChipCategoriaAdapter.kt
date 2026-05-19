package com.banquor.ui.principal.adapters.busqueda

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.restaurantes.model.CategoriaFiltro

class ChipCategoriaAdapter(
    private val onClick: (CategoriaFiltro) -> Unit,
    private val toggleable: Boolean = false
) : RecyclerView.Adapter<ChipCategoriaAdapter.VH>() {

    private val items = mutableListOf<CategoriaFiltro>()

    inner class VH(v: View) : RecyclerView.ViewHolder(v) {
        val tvChip: TextView = v as TextView
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH =
        VH(LayoutInflater.from(parent.context).inflate(R.layout.item_chip_categoria, parent, false))

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        val context = holder.itemView.context
        holder.tvChip.text = item.nombre
        holder.tvChip.setBackgroundResource(
            if (item.seleccionada) R.drawable.bg_chip_pill_selected
            else R.drawable.bg_chip_pill_unselected
        )
        holder.tvChip.setTextColor(
            ContextCompat.getColor(
                context,
                if (item.seleccionada) R.color.white else R.color.text
            )
        )
        holder.itemView.setOnClickListener {
            if (toggleable) {
                item.seleccionada = !item.seleccionada
                notifyItemChanged(position)
            }
            onClick(item)
        }
    }

    fun submitList(lista: List<CategoriaFiltro>) {
        items.clear(); items.addAll(lista); notifyDataSetChanged()
    }

    fun getSeleccionadas(): List<String> = items.filter { it.seleccionada }.map { it.nombre }
}