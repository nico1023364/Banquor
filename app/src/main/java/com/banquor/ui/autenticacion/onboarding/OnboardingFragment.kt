package com.banquor.ui.autenticacion.onboarding

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.banquor.R
import com.banquor.ui.autenticacion.onboarding.adapters.CategoriasAdapter
import com.banquor.ui.autenticacion.onboarding.model.Categorias
import com.banquor.ui.principal.FeedPrincipalActivity
import com.google.android.material.button.MaterialButton


class OnboardingFragment : Fragment(R.layout.fragment_onboarding) {

    private val listaProductos = mutableListOf(
        Categorias("Pizza", R.drawable.icon_pizza, false),
        Categorias("Pizza", R.drawable.icon_pizza, false),
        Categorias("Pizza", R.drawable.icon_pizza, false),
        Categorias("Pizza", R.drawable.icon_pizza, false),
        Categorias("Pizza", R.drawable.icon_pizza, false),
        Categorias("Pizza", R.drawable.icon_pizza, false),
        Categorias("Pizza", R.drawable.icon_pizza, false),
        Categorias("Pizza", R.drawable.icon_pizza, false)


    )

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<RecyclerView>(R.id.recycler_productos)
        recyclerView.layoutManager = GridLayoutManager(requireContext(), 3)
        recyclerView.adapter = CategoriasAdapter(listaProductos)

        val btnContinuar = view.findViewById<MaterialButton>(R.id.btn_continuar_onboarding)
        btnContinuar.setOnClickListener {
            startActivity(Intent(requireContext(), FeedPrincipalActivity::class.java))
            requireActivity().finish()
        }

        val tvOmitir = view.findViewById<TextView>(R.id.tv_omitir_onboarding)
        tvOmitir.setOnClickListener {
            startActivity(Intent(requireContext(), FeedPrincipalActivity::class.java))
            requireActivity().finish()
        }
    }
}