package com.banquor.ui.autenticacion.onboarding.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.autenticacion.onboarding.model.Categorias

class CategoriasAdapter(
    private val productos: MutableList<Categorias>
) : RecyclerView.Adapter<CategoriasAdapter.ProductoViewHolder>() {

    inner class ProductoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val container: LinearLayout = itemView.findViewById(R.id.item_container)
        val imagen: ImageView = itemView.findViewById(R.id.img_producto)
        val nombre: TextView = itemView.findViewById(R.id.tv_nombre)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_categorias, parent, false)
        return ProductoViewHolder(view)
    }

    override fun getItemCount(): Int = productos.size

    override fun onBindViewHolder(holder: ProductoViewHolder, position: Int) {
        val producto = productos[position]

        holder.imagen.setImageResource(producto.imagenRes)
        holder.nombre.text = producto.nombre

        if (producto.seleccionado) {
            holder.container.setBackgroundResource(R.drawable.bg_item_categoria_selected)
        } else {
            holder.container.setBackgroundResource(R.drawable.bg_item_categoria_normal)
        }

        holder.container.setOnClickListener {
            producto.seleccionado = !producto.seleccionado
            notifyItemChanged(position)
        }
    }
}