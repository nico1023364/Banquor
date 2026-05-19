package com.banquor.ui.publicaciones.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.publicaciones.model.Comentario

class ComentarioAdapter(
    private val onResponder: (Comentario) -> Unit = {}
) : RecyclerView.Adapter<ComentarioAdapter.VH>() {

    private val comentarios = mutableListOf<Comentario>()
    private val likesLocales = mutableMapOf<Int, Boolean>()

    inner class VH(v: View) : RecyclerView.ViewHolder(v) {
        val imgAvatar: ImageView = v.findViewById(R.id.img_avatar_comentario)
        val tvUsuario: TextView = v.findViewById(R.id.tv_usuario_comentario)
        val tvTiempo: TextView = v.findViewById(R.id.tv_tiempo_comentario)
        val tvTexto: TextView = v.findViewById(R.id.tv_texto_comentario)
        val tvLikes: TextView = v.findViewById(R.id.tv_likes_comentario)
        val btnLike: ImageView = v.findViewById(R.id.btn_like_comentario)
        val btnMeGusta: TextView = v.findViewById(R.id.btn_me_gusta_comentario)
        val btnResponder: TextView = v.findViewById(R.id.btn_responder_comentario)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH =
        VH(LayoutInflater.from(parent.context).inflate(R.layout.item_comentario, parent, false))

    override fun getItemCount(): Int = comentarios.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val c = comentarios[position]
        holder.imgAvatar.setImageResource(c.avatarRes)
        holder.tvUsuario.text = c.usuario
        holder.tvTiempo.text = c.tiempo
        holder.tvTexto.text = c.texto

        val marcado = likesLocales[c.id] ?: c.likeMarcado
        val likesActuales = if (marcado) c.likes + 1 else c.likes
        holder.tvLikes.text = likesActuales.toString()
        holder.btnLike.setImageResource(
            if (marcado) R.drawable.ic_heart_filled else R.drawable.ic_heart_outline_small
        )

        val toggleLike = {
            likesLocales[c.id] = !(likesLocales[c.id] ?: c.likeMarcado)
            notifyItemChanged(holder.adapterPosition)
        }
        holder.btnLike.setOnClickListener { toggleLike() }
        holder.btnMeGusta.setOnClickListener { toggleLike() }
        holder.btnResponder.setOnClickListener { onResponder(c) }
    }

    fun submitList(nuevaLista: List<Comentario>) {
        comentarios.clear(); comentarios.addAll(nuevaLista); notifyDataSetChanged()
    }
}