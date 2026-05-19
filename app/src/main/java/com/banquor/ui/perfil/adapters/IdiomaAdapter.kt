package com.banquor.ui.perfil.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.perfil.model.Idioma

class IdiomaAdapter(
    private val onClick: (Idioma) -> Unit
) : RecyclerView.Adapter<IdiomaAdapter.VH>() {

    private val items = mutableListOf<Idioma>()
    private var codigoSeleccionado: String = "es"

    inner class VH(v: View) : RecyclerView.ViewHolder(v) {
        val tvBandera: TextView = v.findViewById(R.id.tv_bandera_idioma)
        val tvNombre: TextView = v.findViewById(R.id.tv_nombre_idioma)
        val imgCheck: ImageView = v.findViewById(R.id.img_check_idioma)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH =
        VH(LayoutInflater.from(parent.context).inflate(R.layout.item_idioma, parent, false))

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val idioma = items[position]
        holder.tvBandera.text = idioma.banderaEmoji
        holder.tvNombre.text = idioma.nombre
        holder.imgCheck.visibility =
            if (idioma.codigo == codigoSeleccionado) View.VISIBLE else View.GONE
        holder.itemView.setOnClickListener {
            codigoSeleccionado = idioma.codigo
            notifyDataSetChanged()
            onClick(idioma)
        }
    }

    fun submitList(nuevaLista: List<Idioma>, codigoActual: String) {
        items.clear(); items.addAll(nuevaLista)
        codigoSeleccionado = codigoActual
        notifyDataSetChanged()
    }
}