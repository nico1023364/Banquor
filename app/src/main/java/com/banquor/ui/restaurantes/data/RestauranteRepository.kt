package com.banquor.ui.restaurantes.data

import com.banquor.R
import com.banquor.ui.restaurantes.model.CategoriaFiltro
import com.banquor.ui.restaurantes.model.FotoRestaurante
import com.banquor.ui.restaurantes.model.PlatoMenu
import com.banquor.ui.restaurantes.model.Restaurante

object RestauranteRepository {

    private val restaurantes = listOf(
        Restaurante(
            id = 1,
            nombre = "La Trattoria",
            subtitulo = "Cocina italiana"
        ),
        Restaurante(
            id = 2,
            nombre = "Sweet Tooth",
            subtitulo = "Postres y café"
        )
    )

    private val categoriasMenu = listOf(
        CategoriaFiltro("entradas", "Entradas", true),
        CategoriaFiltro("principales", "Principales"),
        CategoriaFiltro("postres", "Postres"),
        CategoriaFiltro("bebidas", "Bebidas")
    )

    private val categoriasFotos = listOf(
        CategoriaFiltro("todas", "Todas", true),
        CategoriaFiltro("comida", "Comida"),
        CategoriaFiltro("interior", "Interior"),
        CategoriaFiltro("exterior", "Exterior")
    )

    private val platos = listOf(
        PlatoMenu(
            id = 1,
            restauranteId = 1,
            categoriaId = "entradas",
            nombre = "Bruschetta Clásica",
            descripcion = "Pan tostado con tomate, albahaca y aceite de oliva",
            precio = "$85",
            imagenRes = R.drawable.post_dessert
        ),
        PlatoMenu(
            id = 2,
            restauranteId = 1,
            categoriaId = "principales",
            nombre = "Pizza Margarita",
            descripcion = "Pizza tradicional italiana con tomate y mozzarella",
            precio = "$145",
            imagenRes = R.drawable.post_pizza
        ),

        PlatoMenu(
            id = 3,
            restauranteId = 2,
            categoriaId = "postres",
            nombre = "Cheesecake de Frutos Rojos",
            descripcion = "Pastel cremoso con salsa de frutos rojos",
            precio = "$95",
            imagenRes = R.drawable.post_dessert
        ),
        PlatoMenu(
            id = 4,
            restauranteId = 2,
            categoriaId = "bebidas",
            nombre = "Capuccino Vainilla",
            descripcion = "Café espumoso con toque de vainilla",
            precio = "$40",
            imagenRes = null
        )

    )

    private val fotos = listOf(
        FotoRestaurante(1, 1, "comida", R.drawable.post_pizza),
        FotoRestaurante(2, 1, "interior", R.drawable.post_pizza),
        FotoRestaurante(3, 1, "exterior", R.drawable.post_pizza),

        FotoRestaurante(4, 2, "comida", R.drawable.post_dessert),
        FotoRestaurante(5, 2, "interior", R.drawable.post_dessert),
        FotoRestaurante(6, 2, "exterior", R.drawable.post_dessert)
    )

    fun obtenerRestaurante(restauranteId: Int): Restaurante {
        return restaurantes.firstOrNull { it.id == restauranteId }
            ?: Restaurante(
                id = restauranteId,
                nombre = "Restaurante no encontrado",
                subtitulo = "Sin información"
            )
    }

    fun obtenerCategoriasMenu(): MutableList<CategoriaFiltro> {
        return categoriasMenu.map { it.copy() }.toMutableList()
    }

    fun obtenerCategoriasFotos(): MutableList<CategoriaFiltro> {
        return categoriasFotos.map { it.copy() }.toMutableList()
    }

    fun obtenerPlatos(restauranteId: Int, categoriaId: String): List<PlatoMenu> {
        return platos.filter {
            it.restauranteId == restauranteId && it.categoriaId == categoriaId
        }
    }

    fun obtenerFotos(restauranteId: Int, categoriaId: String): List<FotoRestaurante> {
        return fotos.filter {
            it.restauranteId == restauranteId &&
                    (categoriaId == "todas" || it.categoriaId == categoriaId)
        }
    }
}