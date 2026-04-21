package com.banquor.ui.perfil.data

import com.banquor.ui.perfil.model.EstadoGuardado
import com.banquor.ui.perfil.model.FiltroGuardado
import com.banquor.ui.perfil.model.Guardado
import com.banquor.ui.perfil.model.TipoGuardado

object GuardadosRepository {

    private val guardados = listOf(
        Guardado(
            id = 1,
            tipo = TipoGuardado.RESTAURANTE,
            nombre = "La Trattoria",
            categoria = "Italiana",
            rating = "4.8",
            estado = EstadoGuardado.VISITADO
        ),
        Guardado(
            id = 2,
            tipo = TipoGuardado.RESTAURANTE,
            nombre = "El Rincón del Mar",
            categoria = "Mariscos",
            rating = "4.6",
            estado = EstadoGuardado.PENDIENTE
        ),
        Guardado(
            id = 3,
            tipo = TipoGuardado.RESTAURANTE,
            nombre = "Café de la Esquina",
            categoria = "Cafetería",
            rating = "4.9",
            estado = EstadoGuardado.VISITADO
        ),
        Guardado(
            id = 4,
            tipo = TipoGuardado.RESTAURANTE,
            nombre = "Burger Joint",
            categoria = "Americana",
            rating = "4.4",
            estado = EstadoGuardado.PENDIENTE
        ),
        Guardado(
            id = 5,
            tipo = TipoGuardado.RESENA,
            nombre = "Mi reseña en La Trattoria",
            categoria = "Reseña",
            rating = "5.0",
            estado = EstadoGuardado.VISITADO
        ),
        Guardado(
            id = 6,
            tipo = TipoGuardado.LISTA,
            nombre = "Brunch favoritos",
            categoria = "Lista personalizada",
            rating = "—",
            estado = EstadoGuardado.VISITADO
        )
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
}