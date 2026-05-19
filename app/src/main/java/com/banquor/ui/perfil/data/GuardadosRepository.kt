package com.banquor.ui.perfil.data

import com.banquor.R
import com.banquor.ui.perfil.model.EstadoGuardado
import com.banquor.ui.perfil.model.FiltroGuardado
import com.banquor.ui.perfil.model.Guardado
import com.banquor.ui.perfil.model.TipoGuardado

object GuardadosRepository {

    private val guardados = mutableListOf(
        Guardado(1, 1, TipoGuardado.RESTAURANTE, "La Trattoria", "Italiana", "4.8",
            EstadoGuardado.VISITADO, R.drawable.post_pizza),
        Guardado(2, 3, TipoGuardado.RESTAURANTE, "El Rincón del Mar", "Mariscos", "4.6",
            EstadoGuardado.PENDIENTE, R.drawable.post_pizza),
        Guardado(3, 2, TipoGuardado.RESTAURANTE, "Café de la Esquina", "Cafetería", "4.9",
            EstadoGuardado.VISITADO, R.drawable.post_dessert),
        Guardado(4, 5, TipoGuardado.RESTAURANTE, "Burger Joint", "Americana", "4.4",
            EstadoGuardado.PENDIENTE, R.drawable.post_pizza),
        Guardado(5, 1, TipoGuardado.RESENA, "Mi reseña en La Trattoria", "Reseña", "5.0",
            EstadoGuardado.VISITADO, R.drawable.post_pizza),
        Guardado(6, 0, TipoGuardado.LISTA, "Brunch favoritos", "Lista personalizada", "—",
            EstadoGuardado.VISITADO, R.drawable.post_dessert)
    )

    fun obtenerFiltros(): MutableList<FiltroGuardado> {
        return mutableListOf(
            FiltroGuardado(TipoGuardado.RESTAURANTE, "Restaurantes", true),
            FiltroGuardado(TipoGuardado.RESENA, "Reseñas"),
            FiltroGuardado(TipoGuardado.LISTA, "Listas")
        )
    }

    fun obtenerGuardados(tipo: TipoGuardado): List<Guardado> {
        return guardados.filter { it.tipo == tipo }
    }

    fun toggleGuardado(id: Int) {
        guardados.removeAll { it.id == id }
    }
}