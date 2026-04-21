package com.banquor.ui.restaurantes.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.restaurantes.model.PlatoMenu

class MenuRestauranteAdapter : RecyclerView.Adapter<MenuRestauranteAdapter.MenuViewHolder>() {

    private val platos = mutableListOf<PlatoMenu>()

    inner class MenuViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNombre: TextView = itemView.findViewById(R.id.tv_nombre_plato)
        val tvDescripcion: TextView = itemView.findViewById(R.id.tv_descripcion_plato)
        val tvPrecio: TextView = itemView.findViewById(R.id.tv_precio_plato)
        val imgPlato: ImageView = itemView.findViewById(R.id.img_plato_menu)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MenuViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_plato_menu, parent, false)
        return MenuViewHolder(view)
    }

    override fun getItemCount(): Int = platos.size

    override fun onBindViewHolder(holder: MenuViewHolder, position: Int) {
        val item = platos[position]

        holder.tvNombre.text = item.nombre
        holder.tvDescripcion.text = item.descripcion
        holder.tvPrecio.text = item.precio

        if (item.imagenRes != null) {
            holder.imgPlato.visibility = View.VISIBLE
            holder.imgPlato.setImageResource(item.imagenRes)
        } else {
            holder.imgPlato.visibility = View.GONE
        }
    }

    fun submitList(nuevaLista: List<PlatoMenu>) {
        platos.clear()
        platos.addAll(nuevaLista)
        notifyDataSetChanged()
    }
}