package com.banquor.ui.mensajes.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.mensajes.model.Mensaje
import com.banquor.ui.mensajes.model.TipoMensaje

class MensajeAdapter : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private val items = mutableListOf<Mensaje>()

    companion object {
        private const val TIPO_RECIBIDO = 0
        private const val TIPO_ENVIADO = 1
        private const val TIPO_RESTAURANTE = 2
    }

    inner class VHRecibido(v: View) : RecyclerView.ViewHolder(v) {
        val tv: TextView = v.findViewById(R.id.tv_mensaje_recibido)
    }

    inner class VHEnviado(v: View) : RecyclerView.ViewHolder(v) {
        val tv: TextView = v.findViewById(R.id.tv_mensaje_enviado)
    }

    inner class VHRestaurante(v: View) : RecyclerView.ViewHolder(v) {
        val img: ImageView = v.findViewById(R.id.img_restaurante_msg)
        val nombre: TextView = v.findViewById(R.id.tv_nombre_restaurante_msg)
        val rating: TextView = v.findViewById(R.id.tv_rating_restaurante_msg)
        val categoria: TextView = v.findViewById(R.id.tv_categoria_restaurante_msg)
    }

    override fun getItemViewType(position: Int): Int {
        val m = items[position]
        return when {
            m.tipo == TipoMensaje.RESTAURANTE -> TIPO_RESTAURANTE
            m.esMio -> TIPO_ENVIADO
            else -> TIPO_RECIBIDO
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            TIPO_ENVIADO -> VHEnviado(inflater.inflate(R.layout.item_mensaje_enviado, parent, false))
            TIPO_RESTAURANTE -> VHRestaurante(inflater.inflate(R.layout.item_mensaje_restaurante, parent, false))
            else -> VHRecibido(inflater.inflate(R.layout.item_mensaje_recibido, parent, false))
        }
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val m = items[position]
        when (holder) {
            is VHEnviado -> holder.tv.text = m.texto
            is VHRecibido -> holder.tv.text = m.texto
            is VHRestaurante -> {
                if (m.restauranteImagenRes != 0) holder.img.setImageResource(m.restauranteImagenRes)
                holder.nombre.text = m.restauranteNombre ?: ""
                holder.rating.text = m.restauranteRating?.toString() ?: ""
                holder.categoria.text = m.restauranteCategoria ?: ""
            }
        }
    }

    fun submitList(nueva: List<Mensaje>) {
        items.clear(); items.addAll(nueva); notifyDataSetChanged()
    }

    fun agregarMensaje(m: Mensaje) {
        items.add(m); notifyItemInserted(items.size - 1)
    }
}