package com.banquor.ui.perfil.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.perfil.model.PreguntaFrecuente

class FAQAdapter : RecyclerView.Adapter<FAQAdapter.VH>() {

    private val items = mutableListOf<PreguntaFrecuente>()

    inner class VH(v: View) : RecyclerView.ViewHolder(v) {
        val card: LinearLayout = v.findViewById(R.id.card_faq)
        val tvPregunta: TextView = v.findViewById(R.id.tv_pregunta_faq)
        val tvRespuesta: TextView = v.findViewById(R.id.tv_respuesta_faq)
        val imgChevron: ImageView = v.findViewById(R.id.img_chevron_faq)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH =
        VH(LayoutInflater.from(parent.context).inflate(R.layout.item_faq, parent, false))

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val p = items[position]
        holder.tvPregunta.text = p.pregunta
        holder.tvRespuesta.text = p.respuesta

        if (p.expandida) {
            holder.card.setBackgroundResource(R.drawable.bg_card_faq_expanded)
            holder.tvRespuesta.visibility = View.VISIBLE
            holder.imgChevron.rotation = 180f
        } else {
            holder.card.setBackgroundResource(R.drawable.bg_card_faq)
            holder.tvRespuesta.visibility = View.GONE
            holder.imgChevron.rotation = 0f
        }

        holder.card.setOnClickListener {
            p.expandida = !p.expandida
            notifyItemChanged(holder.adapterPosition)
        }
    }

    fun submitList(nuevaLista: List<PreguntaFrecuente>) {
        items.clear(); items.addAll(nuevaLista); notifyDataSetChanged()
    }
}