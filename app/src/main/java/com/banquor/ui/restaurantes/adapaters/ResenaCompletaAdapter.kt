package com.banquor.ui.restaurantes.adapters

import android.net.Uri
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

class ResenaCompletaAdapter : RecyclerView.Adapter<ResenaCompletaAdapter.ResenaViewHolder>() {

    private val resenas = mutableListOf<Resena>()
    private val likesMarcados = mutableSetOf<Int>()

    inner class ResenaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgAvatar: ImageView = itemView.findViewById(R.id.img_avatar_resena_full)
        val tvUsuario: TextView = itemView.findViewById(R.id.tv_usuario_resena_full)
        val tvTiempo: TextView = itemView.findViewById(R.id.tv_tiempo_resena_full)
        val tvTexto: TextView = itemView.findViewById(R.id.tv_texto_resena_full)
        val tvLikes: TextView = itemView.findViewById(R.id.tv_likes_resena_full)
        val llEstrellas: LinearLayout = itemView.findViewById(R.id.ll_estrellas_resena_full)
        val llFotos: LinearLayout = itemView.findViewById(R.id.ll_fotos_resena)
        val llLike: LinearLayout = itemView.findViewById(R.id.ll_like_resena)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ResenaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_resena_completa, parent, false)
        return ResenaViewHolder(view)
    }

    override fun getItemCount(): Int = resenas.size

    override fun onBindViewHolder(holder: ResenaViewHolder, position: Int) {
        val resena = resenas[position]
        val context = holder.itemView.context
        val density = context.resources.displayMetrics.density

        holder.imgAvatar.setImageResource(resena.avatarRes)
        holder.tvUsuario.text = resena.usuario
        holder.tvTiempo.text = context.getString(R.string.hace_tiempo, resena.tiempo)
        holder.tvTexto.text = resena.texto

        // Estrellas
        holder.llEstrellas.removeAllViews()
        for (i in 1..5) {
            val estrella = ImageView(context).apply {
                layoutParams = LinearLayout.LayoutParams(40, 40).apply {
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

        // Fotos (mezclando res IDs y URIs)
        holder.llFotos.removeAllViews()
        val tieneFotos = resena.fotosRes.isNotEmpty() || resena.fotosUri.isNotEmpty()
        if (tieneFotos) {
            holder.llFotos.visibility = View.VISIBLE
            var idx = 0
            resena.fotosRes.take(3).forEach { fotoRes ->
                holder.llFotos.addView(crearMiniaturaFoto(context, density, resRes = fotoRes, primero = idx == 0))
                idx++
            }
            resena.fotosUri.take(3 - idx).forEach { uriStr ->
                holder.llFotos.addView(crearMiniaturaFoto(context, density, uri = uriStr, primero = idx == 0))
                idx++
            }
        } else {
            holder.llFotos.visibility = View.GONE
        }

        // Like toggle
        val likeMarcado = likesMarcados.contains(resena.id)
        val likesActuales = if (likeMarcado) resena.likes + 1 else resena.likes
        holder.tvLikes.text = likesActuales.toString()
        holder.llLike.setOnClickListener {
            if (likesMarcados.contains(resena.id)) likesMarcados.remove(resena.id)
            else likesMarcados.add(resena.id)
            notifyItemChanged(holder.adapterPosition)
        }
    }

    private fun crearMiniaturaFoto(
        context: android.content.Context,
        density: Float,
        resRes: Int = 0,
        uri: String? = null,
        primero: Boolean
    ): ImageView {
        return ImageView(context).apply {
            layoutParams = LinearLayout.LayoutParams(
                (60 * density).toInt(),
                (60 * density).toInt()
            ).apply {
                marginStart = if (primero) 0 else (8 * density).toInt()
            }
            scaleType = ImageView.ScaleType.CENTER_CROP
            setBackgroundResource(R.drawable.bg_image_post_rounded)
            clipToOutline = true
            if (uri != null) {
                try { setImageURI(Uri.parse(uri)) } catch (_: Exception) {
                    setImageResource(R.drawable.post_pizza)
                }
            } else if (resRes != 0) {
                setImageResource(resRes)
            }
        }
    }

    fun submitList(nuevaLista: List<Resena>) {
        resenas.clear()
        resenas.addAll(nuevaLista)
        notifyDataSetChanged()
    }
}