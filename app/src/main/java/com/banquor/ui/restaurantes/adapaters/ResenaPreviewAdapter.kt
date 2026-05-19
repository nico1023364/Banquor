package com.banquor.ui.restaurantes.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.restaurantes.model.Resena

class ResenaPreviewAdapter : RecyclerView.Adapter<ResenaPreviewAdapter.ResenaViewHolder>() {

    private val resenas = mutableListOf<Resena>()

    inner class ResenaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgAvatar: ImageView = itemView.findViewById(R.id.img_avatar_resena)
        val tvUsuario: TextView = itemView.findViewById(R.id.tv_usuario_resena)
        val tvTexto: TextView = itemView.findViewById(R.id.tv_texto_resena)
        val llEstrellas: LinearLayout = itemView.findViewById(R.id.ll_estrellas_resena)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ResenaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_resena_preview, parent, false)
        return ResenaViewHolder(view)
    }

    override fun getItemCount(): Int = resenas.size

    override fun onBindViewHolder(holder: ResenaViewHolder, position: Int) {
        val resena = resenas[position]
        val context = holder.itemView.context

        holder.imgAvatar.setImageResource(resena.avatarRes)
        holder.tvUsuario.text = resena.usuario
        holder.tvTexto.text = resena.texto

        // Pinta las estrellas dinámicamente
        holder.llEstrellas.removeAllViews()
        for (i in 1..5) {
            val estrella = ImageView(context).apply {
                layoutParams = LinearLayout.LayoutParams(36, 36).apply {
                    marginStart = if (i == 1) 0 else 4
                }
                setImageResource(R.drawable.ic_star_filled)
                setColorFilter(
                    ContextCompat.getColor(
                        context,
                        if (i <= resena.rating) R.color.secondary else R.color.strokes_inputs
                    )
                )
            }
            holder.llEstrellas.addView(estrella)
        }
    }

    fun submitList(nuevaLista: List<Resena>) {
        resenas.clear()
        resenas.addAll(nuevaLista)
        notifyDataSetChanged()
    }
}