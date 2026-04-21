package com.banquor.ui.principal.adapters.notificaciones

import android.graphics.Typeface
import android.text.SpannableString
import android.text.Spanned
import android.text.style.StyleSpan
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.principal.model.notificaciones.Notificacion
import com.banquor.ui.principal.model.notificaciones.TipoNotificacion

class NotificacionesAdapter : RecyclerView.Adapter<NotificacionesAdapter.NotificacionViewHolder>() {

    private val notificaciones = mutableListOf<Notificacion>()

    inner class NotificacionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgAvatar: ImageView = itemView.findViewById(R.id.img_avatar_notificacion)
        val imgTipo: ImageView = itemView.findViewById(R.id.img_tipo_notificacion)
        val tvMensaje: TextView = itemView.findViewById(R.id.tv_mensaje_notificacion)
        val tvTiempo: TextView = itemView.findViewById(R.id.tv_tiempo_notificacion)
        val viewDot: View = itemView.findViewById(R.id.view_dot_no_leida)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NotificacionViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_notificacion, parent, false)
        return NotificacionViewHolder(view)
    }

    override fun getItemCount(): Int = notificaciones.size

    override fun onBindViewHolder(holder: NotificacionViewHolder, position: Int) {
        val item = notificaciones[position]

        holder.imgAvatar.setImageResource(item.avatarRes)
        holder.tvTiempo.text = item.tiempo
        holder.viewDot.visibility = if (item.leida) View.GONE else View.VISIBLE

        val mensajeCompleto = "${item.emisor} ${item.mensaje}"
        val spannable = SpannableString(mensajeCompleto)
        spannable.setSpan(
            StyleSpan(Typeface.BOLD),
            0,
            item.emisor.length,
            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        )
        holder.tvMensaje.text = spannable

        when (item.tipo) {
            TipoNotificacion.LIKE -> {
                holder.imgTipo.setImageResource(R.drawable.ic_notif_like)
            }
            TipoNotificacion.COMMENT -> {
                holder.imgTipo.setImageResource(R.drawable.ic_notif_comment)
            }
            TipoNotificacion.FOLLOW -> {
                holder.imgTipo.setImageResource(R.drawable.ic_notif_follow)
            }
            TipoNotificacion.LOCATION -> {
                holder.imgTipo.setImageResource(R.drawable.ic_notif_location)
            }
        }
    }

    fun submitList(nuevaLista: List<Notificacion>) {
        notificaciones.clear()
        notificaciones.addAll(nuevaLista)
        notifyDataSetChanged()
    }
}