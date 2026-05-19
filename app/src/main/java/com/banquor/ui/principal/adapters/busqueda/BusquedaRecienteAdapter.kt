package com.banquor.ui.principal.adapters.busqueda

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.principal.model.busqueda.BusquedaReciente

class BusquedaRecienteAdapter(
    private val onClick: (BusquedaReciente) -> Unit,
    private val onEliminar: (BusquedaReciente) -> Unit
) : RecyclerView.Adapter<BusquedaRecienteAdapter.VH>() {

    private val items = mutableListOf<BusquedaReciente>()

    inner class VH(v: View) : RecyclerView.ViewHolder(v) {
        val tvTexto: TextView = v.findViewById(R.id.tv_texto_reciente)
        val btnEliminar: ImageView = v.findViewById(R.id.btn_eliminar_reciente)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH =
        VH(LayoutInflater.from(parent.context).inflate(R.layout.item_busqueda_reciente, parent, false))

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.tvTexto.text = item.texto
        holder.itemView.setOnClickListener { onClick(item) }
        holder.btnEliminar.setOnClickListener { onEliminar(item) }
    }

    fun submitList(lista: List<BusquedaReciente>) {
        items.clear(); items.addAll(lista); notifyDataSetChanged()
    }
}